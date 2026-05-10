package com.foodordering.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<FoodItem> foodItems;

    public Category() {}
    public Category(Long id, String name, List<FoodItem> foodItems) {
        this.id = id;
        this.name = name;
        this.foodItems = foodItems;
    }

    public static class CategoryBuilder {
        private String name;
        public CategoryBuilder name(String name) { this.name = name; return this; }
        public Category build() { return new Category(null, name, null); }
    }
    public static CategoryBuilder builder() { return new CategoryBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<FoodItem> getFoodItems() { return foodItems; }
    public void setFoodItems(List<FoodItem> foodItems) { this.foodItems = foodItems; }
}
