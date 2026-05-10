package com.foodordering.entity;

import jakarta.persistence.*;

@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "food_item_id")
    private FoodItem foodItem;

    private Integer quantity;

    public CartItem() {}
    public CartItem(Long id, Cart cart, FoodItem foodItem, Integer quantity) {
        this.id = id;
        this.cart = cart;
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public static class CartItemBuilder {
        private Cart cart;
        private FoodItem foodItem;
        private Integer quantity;
        public CartItemBuilder cart(Cart cart) { this.cart = cart; return this; }
        public CartItemBuilder foodItem(FoodItem foodItem) { this.foodItem = foodItem; return this; }
        public CartItemBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public CartItem build() { return new CartItem(null, cart, foodItem, quantity); }
    }
    public static CartItemBuilder builder() { return new CartItemBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }
    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
