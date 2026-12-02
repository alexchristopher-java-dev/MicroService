package com.ecomerce.inventory.model;

import lombok.Data;

@Data
public class PlaceOrderReq {

    private Integer orderId;
    private Integer count;
}
