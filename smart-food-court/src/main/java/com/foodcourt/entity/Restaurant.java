package com.foodcourt.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurants")
public class Restaurant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String location;
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "varchar(30)")
    private RestaurantStatus status;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public RestaurantStatus getStatus() { return status; }
}
