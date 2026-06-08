package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

    public Integer getId() { 
        return id;
     }
    public void setId(Integer id) { 
        this.id = id; 
    }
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
    public Warehouse getWarehouse() {
         return warehouse;
         }
    public void setWarehouse(Warehouse warehouse) { 
        this.warehouse = warehouse;
     }
    public Shop getShop() {
         return shop; 
        }
    public void setShop(Shop shop) {
         this.shop = shop;
         }
}