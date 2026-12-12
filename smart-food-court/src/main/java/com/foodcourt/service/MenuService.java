package com.foodcourt.service;

import com.foodcourt.dto.MenuItemDto;
import com.foodcourt.repository.FoodItemRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MenuService {
    private final FoodItemRepository items;

    public MenuService(FoodItemRepository items) { this.items = items; }

    @Transactional(readOnly = true)
    public List<MenuItemDto> getMenu() {
        return items.findMenu().stream()
            .map(f -> new MenuItemDto(f.getId(), f.getRestaurant().getName(),
                    f.getRestaurant().getLocation(), f.getName(), f.getPrice(),
                    f.isVegetarian(), f.isOrderable()))
            .toList();
    }
}
