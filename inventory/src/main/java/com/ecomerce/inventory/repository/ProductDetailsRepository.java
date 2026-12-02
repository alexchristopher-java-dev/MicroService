package com.ecomerce.inventory.repository;

import com.ecomerce.inventory.dto.ProductDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDetailsRepository extends JpaRepository<ProductDetails, Integer> {

    @Query(value = "select * from product_details where id = :id", nativeQuery = true)
    ProductDetails findByProductId(Integer id);
}
