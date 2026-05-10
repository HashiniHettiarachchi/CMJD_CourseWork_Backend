package com.foodordering.controller;

import com.foodordering.entity.Cart;
import com.foodordering.entity.User;
import com.foodordering.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<Cart> getCart(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(cartService.getCartByUser(user));
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addItemToCart(
            @AuthenticationPrincipal User user,
            @RequestParam Long foodItemId,
            @RequestParam Integer quantity
    ) {
        return ResponseEntity.ok(cartService.addItemToCart(user, foodItemId, quantity));
    }

    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<Cart> removeItemFromCart(
            @AuthenticationPrincipal User user,
            @PathVariable Long cartItemId
    ) {
        return ResponseEntity.ok(cartService.removeItemFromCart(user, cartItemId));
    }
}
