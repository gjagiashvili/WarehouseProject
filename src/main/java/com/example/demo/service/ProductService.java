package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.model.Shop;
import com.example.demo.model.Warehouse;
import com.example.demo.dto.ProductDTO;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ShopRepository;
import com.example.demo.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;
    private final WarehouseRepository warehouseRepository;

    public ProductService(ProductRepository productRepository, ShopRepository shopRepository, WarehouseRepository warehouseRepository) {
        this.productRepository = productRepository;
        this.shopRepository = shopRepository;
        this.warehouseRepository = warehouseRepository;
    }

    public void addProduct(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        if (dto.getWarehouseId() != null) {
            Warehouse w = warehouseRepository.findById(dto.getWarehouseId())
                    .orElseThrow(() -> new RuntimeException("Error"));
            product.setWarehouse(w);
        }

        if (dto.getShopId() != null) {
            Shop s = shopRepository.findById(dto.getShopId())
                    .orElseThrow(() -> new RuntimeException("Error"));
            product.setShop(s);
        }

        productRepository.save(product);
    }
}