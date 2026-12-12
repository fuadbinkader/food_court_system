package com.foodcourt.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "food_items")
public class FoodItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;   // many items belong to one restaurant
    private String name;
    private BigDecimal price;
    private boolean vegetarian;
    private boolean available;

    public Long getId() { return id; }
    public Restaurant getRestaurant() { return restaurant; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public boolean isVegetarian() { return vegetarian; }

    /** The item decides for itself whether it can be ordered (encapsulation). */
    public boolean isOrderable() {
        return available && restaurant.getStatus() == RestaurantStatus.OPEN;
    }
}
