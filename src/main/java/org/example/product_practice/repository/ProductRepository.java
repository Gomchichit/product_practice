package org.example.product_practice.repository;

import lombok.Builder;
import org.example.product_practice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingAndPriceBetween(
            String name,
            Long minPrice,
            Long maxPrice
    );

    List<Product> findByPriceBetween(Long minPrice, Long maxPrice);
}
