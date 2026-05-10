package com.foodordering.entity;

import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "food_item_id")
    private FoodItem foodItem;

    private Integer quantity;
    private Double price;

    public OrderItem() {}
    public OrderItem(Long id, Order order, FoodItem foodItem, Integer quantity, Double price) {
        this.id = id;
        this.order = order;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.price = price;
    }

    public static class OrderItemBuilder {
        private Order order;
        private FoodItem foodItem;
        private Integer quantity;
        private Double price;
        public OrderItemBuilder order(Order order) { this.order = order; return this; }
        public OrderItemBuilder foodItem(FoodItem foodItem) { this.foodItem = foodItem; return this; }
        public OrderItemBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public OrderItemBuilder price(Double price) { this.price = price; return this; }
        public OrderItem build() { return new OrderItem(null, order, foodItem, quantity, price); }
    }
    public static OrderItemBuilder builder() { return new OrderItemBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
