package com.ecomerce.inventory.dto;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "product_details")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_availability")
    private String productAvailability;

    @Column(name ="product_count")
    private Integer productCount;

    @Column(name = "prodcut_price")
    private BigDecimal price;
}
