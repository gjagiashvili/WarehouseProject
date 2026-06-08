package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "shop")
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "shop")
    @JsonIgnore
    private List<Product> products;

    @ManyToMany
    @JoinTable(
        name = "shop_warehouse",
        joinColumns = @JoinColumn(name = "shop_id"),
        inverseJoinColumns = @JoinColumn(name = "warehouse_id")
    )
    private List<Warehouse> warehouses;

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
    public List<Warehouse> getWarehouses() { 
        return warehouses; 
    }
    public void setWarehouses(List<Warehouse> warehouses) { 
        this.warehouses = warehouses;
     }
}