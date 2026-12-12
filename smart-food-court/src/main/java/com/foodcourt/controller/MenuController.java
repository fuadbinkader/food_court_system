package com.foodcourt.controller;

import com.foodcourt.dto.MenuItemDto;
import com.foodcourt.service.MenuService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuService menu;

    public MenuController(MenuService menu) { this.menu = menu; }

    @GetMapping
    public List<MenuItemDto> all() { return menu.getMenu(); }
}
