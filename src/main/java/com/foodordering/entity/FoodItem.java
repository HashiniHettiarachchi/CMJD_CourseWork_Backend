package com.foodordering.entity;

import jakarta.persistence.*;

@Entity
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;

    @Enumerated(EnumType.STRING)
    private FoodStatus status;

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public FoodItem() {}
    public FoodItem(Long id, String name, String description, Double price, FoodStatus status, Category category, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.status = status;
        this.category = category;
        this.imageUrl = imageUrl;
    }

    public static class FoodItemBuilder {
        private String name;
        private String description;
        private Double price;
        private FoodStatus status;
        private Category category;
        private String imageUrl;
        public FoodItemBuilder name(String name) { this.name = name; return this; }
        public FoodItemBuilder description(String description) { this.description = description; return this; }
        public FoodItemBuilder price(Double price) { this.price = price; return this; }
        public FoodItemBuilder status(FoodStatus status) { this.status = status; return this; }
        public FoodItemBuilder category(Category category) { this.category = category; return this; }
        public FoodItemBuilder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public FoodItem build() { return new FoodItem(null, name, description, price, status, category, imageUrl); }
    }
    public static FoodItemBuilder builder() { return new FoodItemBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public FoodStatus getStatus() { return status; }
    public void setStatus(FoodStatus status) { this.status = status; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
