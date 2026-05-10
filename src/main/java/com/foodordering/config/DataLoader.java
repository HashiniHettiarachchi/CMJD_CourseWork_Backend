package com.foodordering.config;

import com.foodordering.entity.Category;
import com.foodordering.entity.FoodItem;
import com.foodordering.entity.FoodStatus;
import com.foodordering.entity.User;
import com.foodordering.entity.UserRole;
import com.foodordering.repository.CategoryRepository;
import com.foodordering.repository.FoodItemRepository;
import com.foodordering.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final FoodItemRepository foodItemRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(CategoryRepository categoryRepository, FoodItemRepository foodItemRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.foodItemRepository = foodItemRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("admin").isEmpty() && userRepository.findByEmail("admin@foodiehub.com").isEmpty()) {
            User admin = User.builder()
                    .fullName("Admin User")
                    .email("admin")
                    .password(passwordEncoder.encode("12345678"))
                    .role(UserRole.ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println(">>> Admin user created! (Email: admin, Password: 12345678)");
        }

        if (userRepository.findByEmail("customer").isEmpty() && userRepository.findByEmail("customer@foodiehub.com").isEmpty()) {
            User customer = User.builder()
                    .fullName("Test Customer")
                    .email("customer")
                    .password(passwordEncoder.encode("12345678"))
                    .role(UserRole.CUSTOMER)
                    .build();
            userRepository.save(customer);
            System.out.println(">>> Customer user created! (Email: customer, Password: 12345678)");
        }

        if (categoryRepository.count() == 0) {
            // Create a test category
            Category category = Category.builder().name("Fast Food").build();
            category = categoryRepository.save(category);

            // Create a test food item
            FoodItem foodItem = FoodItem.builder()
                    .name("Classic Burger")
                    .description("Delicious beef burger with cheese")
                    .price(5.99)
                    .status(FoodStatus.AVAILABLE)
                    .category(category)
                    .build();
            foodItemRepository.save(foodItem);

            System.out.println(">>> Test data loaded successfully into MySQL!");
        } else {
            System.out.println(">>> Database already contains data, skipping loader.");
        }
    }
}
