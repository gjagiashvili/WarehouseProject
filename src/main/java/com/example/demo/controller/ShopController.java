package com.example.demo.controller;

import com.example.demo.dto.ShopDTO;
import com.example.demo.service.ShopService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shop")
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    @PostMapping
    public void addShop(@RequestBody ShopDTO dto) {
        shopService.addShop(dto);
    }
}