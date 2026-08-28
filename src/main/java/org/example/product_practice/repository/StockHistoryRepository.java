package org.example.product_practice.repository;

import org.example.product_practice.model.Product;
import org.example.product_practice.model.StockHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockHistoryRepository extends JpaRepository<StockHistory, Long> {

    List<StockHistory> findByProduct(Product product);
}
