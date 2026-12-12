package com.foodcourt.dto;

import java.math.BigDecimal;

public record MenuItemDto(Long id, String restaurant, String location, String name,
                          BigDecimal price, boolean vegetarian, boolean orderable) { }
