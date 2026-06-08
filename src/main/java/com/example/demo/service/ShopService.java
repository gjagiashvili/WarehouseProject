package com.example.demo.service;

import com.example.demo.model.Shop;
import com.example.demo.model.Warehouse;
import com.example.demo.dto.ShopDTO;
import com.example.demo.repository.ShopRepository;
import com.example.demo.repository.WarehouseRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ShopService {

    private final ShopRepository shopRepository;
    private final WarehouseRepository warehouseRepository;

    public ShopService(ShopRepository shopRepository, WarehouseRepository warehouseRepository) {
        this.shopRepository = shopRepository;
        this.warehouseRepository = warehouseRepository;
    }

    public void addShop(ShopDTO dto) {
        Shop shop = new Shop();
        shop.setName(dto.getName());

        if (dto.getWarehouseIds() != null) {
            List<Warehouse> warehouses = new ArrayList<>();
            for (Integer wId : dto.getWarehouseIds()) {
                Warehouse w = warehouseRepository.findById(wId)
                        .orElseThrow(() -> new RuntimeException("Error"));
                warehouses.add(w);
            }
            shop.setWarehouses(warehouses);
        }
        shopRepository.save(shop);
    }
}