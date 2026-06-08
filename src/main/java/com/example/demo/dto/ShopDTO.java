package com.example.demo.dto;

import java.util.List;

public class ShopDTO {

    private String name;
    private List<Integer> warehouseIds;

    public String getName() { 
        return name; 
    }
    public void setName(String name) {
         this.name = name; 
        }
    public List<Integer> getWarehouseIds() { 
        return warehouseIds;
     }
    public void setWarehouseIds(List<Integer> warehouseIds) {
         this.warehouseIds = warehouseIds; 
        }
}