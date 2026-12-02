package com.ecomerce.inventory.controller;

import com.ecomerce.inventory.model.PlaceOrderReq;
import com.ecomerce.inventory.model.ProductReq;
import com.ecomerce.inventory.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/inventory")
@RestController
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping(value = "/add")
    public ResponseEntity<Void> addproduct(@RequestBody ProductReq productReq){
        log.info("Request received is : {}", productReq);
        inventoryService.addproduct(productReq);
        log.info("Request updated successfully");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(value = "/products")
    public <T> ResponseEntity getAllProducts(){
        log.info("Request to get all products");
        return new ResponseEntity(inventoryService.getProductDetails(),HttpStatus.ACCEPTED);
    }

    @PostMapping(value = "/purchase")
    public ResponseEntity placeOrder(@RequestBody PlaceOrderReq placeOrderReq){
        log.info("Order placed request : {}", placeOrderReq);
        boolean isOrderPlace = inventoryService.placeOrder(placeOrderReq);
        if(isOrderPlace) {
            return ResponseEntity.status(HttpStatus.ACCEPTED).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
        }
    }
}
