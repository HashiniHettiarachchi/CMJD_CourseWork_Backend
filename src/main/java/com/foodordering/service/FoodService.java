package com.foodordering.service;

import com.foodordering.entity.FoodItem;
import com.foodordering.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodItemRepository foodItemRepository;

    public FoodService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Food item not found"));
    }

    public FoodItem createFoodItem(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public FoodItem updateFoodItem(Long id, FoodItem foodDetails) {
        FoodItem foodItem = getFoodItemById(id);
        foodItem.setName(foodDetails.getName());
        foodItem.setDescription(foodDetails.getDescription());
        foodItem.setPrice(foodDetails.getPrice());
        foodItem.setStatus(foodDetails.getStatus());
        foodItem.setCategory(foodDetails.getCategory());
        return foodItemRepository.save(foodItem);
    }

    public void deleteFoodItem(Long id) {
        foodItemRepository.deleteById(id);
    }
}
