package com.example.demo.dto;

public class ProductDTO {
    
    private String name;
    private Double price;
    private Integer quantity;
    private Integer warehouseId;
    private Integer shopId;

    public String getName() { 
        return name; 
    }
    public void setName(String name) {
         this.name = name; 
        }
    public Double getPrice() {
         return price;
         }
    public void setPrice(Double price) {
         this.price = price; 
        }
    public Integer getQuantity() {
         return quantity; 
        }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
     }
    public Integer getWarehouseId() {
         return warehouseId; 
        }
    public void setWarehouseId(Integer warehouseId) { 
        this.warehouseId = warehouseId;
     }
    public Integer getShopId() {
         return shopId;
         }
    public void setShopId(Integer shopId) {
        this.shopId = shopId; 
    }
}