package org.example.product_practice.repository;

import jakarta.persistence.LockModeType;
import lombok.Builder;
import org.example.product_practice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p where p.id = :id")
    Optional<Product> findByIdForUpdate(Long id);

    List<Product> findByNameContainingAndPriceBetween(
            String name,
            Long minPrice,
            Long maxPrice
    );

    List<Product> findByPriceBetween(Long minPrice, Long maxPrice);
}
