package com.foodbite.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type; // veg or non-veg
    private Double price;
    
    // Using a simplistic way to store image references. We will just use placeholders on the frontend.
    private String imageUrl;
}
