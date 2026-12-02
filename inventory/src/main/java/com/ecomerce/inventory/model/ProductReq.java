package com.ecomerce.inventory.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductReq {

    private String productName;
    private Integer productCount;
    private BigDecimal price;
}
