package com.ecomerce.inventory.service;

import com.ecomerce.inventory.dto.ProductDetails;
import com.ecomerce.inventory.model.PlaceOrderReq;
import com.ecomerce.inventory.model.ProductReq;
import com.ecomerce.inventory.repository.ProductDetailsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@Slf4j
public class InventoryService {

    private final ProductDetailsRepository productDetailsRepository;

    public InventoryService(ProductDetailsRepository productDetailsRepository){
        this.productDetailsRepository = productDetailsRepository;
    }

    public void addproduct(ProductReq productReq){
        ProductDetails productDetails = new ProductDetails();
        productDetails.setProductAvailability("Y");
        productDetails.setProductCount(productReq.getProductCount());
        productDetails.setProductName(productReq.getProductName());
        productDetails.setPrice(productReq.getPrice());
        productDetailsRepository.save(productDetails);
    }

    public List<ProductDetails> getProductDetails(){
        return productDetailsRepository.findAll()
                .stream()
                .filter(m -> m.getProductAvailability().equalsIgnoreCase("Y"))
                .toList();
    }

    public boolean placeOrder(PlaceOrderReq placeOrderReq) {
        log.info("Order place processing Started");
        ProductDetails productDetails = productDetailsRepository.findByProductId(placeOrderReq.getOrderId());
        if (Objects.nonNull(productDetails) && productDetails.getProductCount() >= placeOrderReq.getCount()) {
            Integer availableCount = productDetails.getProductCount();
            Integer newCount = availableCount - placeOrderReq.getCount();
            productDetails.setProductCount(newCount);
            productDetailsRepository.save(productDetails);
            log.info("Order placed success fully");
            return true;
        }
        log.info("Order not placed");
        return false;
    }
}
