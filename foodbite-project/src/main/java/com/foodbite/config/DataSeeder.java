package com.foodbite.config;

import com.foodbite.entity.FoodItem;
import com.foodbite.repository.FoodRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FoodRepository foodRepository;

    public DataSeeder(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (foodRepository.count() == 0) {
            foodRepository.saveAll(Arrays.asList(
                    new FoodItem(null, "Classic Burger", "non-veg", 199.0, "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&q=80&w=800"),
                    new FoodItem(null, "Veggie Burger", "veg", 149.0, "https://images.unsplash.com/photo-1550547660-d9450f859349?auto=format&fit=crop&q=80&w=800"),
                    new FoodItem(null, "Margherita Pizza", "veg", 299.0, "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?auto=format&fit=crop&q=80&w=800"),
                    new FoodItem(null, "Pepperoni Pizza", "non-veg", 399.0, "https://images.unsplash.com/photo-1628840042765-356cda07504e?auto=format&fit=crop&q=80&w=800"),
                    new FoodItem(null, "Penne Alfredo Pasta", "veg", 249.0, "https://images.unsplash.com/photo-1645112411341-6c4fd023714a?auto=format&fit=crop&q=80&w=800"),
                    new FoodItem(null, "Chicken Tikka Sandwich", "non-veg", 179.0, "https://images.unsplash.com/photo-1528735602780-2552fd46c7af?auto=format&fit=crop&q=80&w=800")
            ));
        }
    }
}
