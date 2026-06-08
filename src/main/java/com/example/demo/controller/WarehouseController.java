package com.example.demo.controller;

import com.example.demo.dto.WarehouseDTO;
import com.example.demo.service.WarehouseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @PostMapping
    public void addWarehouse(@RequestBody WarehouseDTO dto) {
        warehouseService.addWarehouse(dto);
    }
}