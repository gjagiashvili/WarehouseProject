package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "warehouse")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "warehouse")
    @JsonIgnore
    private List<Product> products;

    @ManyToMany(mappedBy = "warehouses")
    @JsonIgnore
    private List<Shop> shops;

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
    public List<Product> getProducts() {
         return products; 
        }
    public void setProducts(List<Product> products) {
         this.products = products;
         }
    public List<Shop> getShops() {
         return shops;
        }
    public void setShops(List<Shop> shops) { 
        this.shops = shops; 
    }
}