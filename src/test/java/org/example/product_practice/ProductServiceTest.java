package org.example.product_practice;

import jakarta.transaction.Transactional;
import org.example.product_practice.dto.ProductRes;
import org.example.product_practice.dto.StockReq;
import org.example.product_practice.dto.StockRes;
import org.example.product_practice.model.Product;
import org.example.product_practice.model.QuantityType;
import org.example.product_practice.model.StockHistory;
import org.example.product_practice.repository.ProductRepository;
import org.example.product_practice.repository.StockHistoryRepository;
import org.example.product_practice.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@Transactional
public class ProductServiceTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockHistoryRepository stockHistoryRepository;

    @Autowired
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        stockHistoryRepository.deleteAll();
    }

    @Test
    void 재고_증가() {
        // given
        Product product = productRepository.save(new Product("상품1", 1000L, 5L));
        StockReq req = new StockReq(10L);

        // when
        StockRes result = productService.increaseStock(product.getId(), req);
        List<StockHistory> histories = stockHistoryRepository.findByProduct(product);

        // then
        assertThat(result.getStock()).isEqualTo(15L);
        assertThat(histories.getFirst().getAfterStock()).isEqualTo(15L);
        assertThat(histories.getFirst().getBeforeStock()).isEqualTo(5L);
        assertThat(histories.getFirst().getQuantity()).isEqualTo(10L);
        assertThat(histories.getFirst().getType()).isEqualTo(QuantityType.INCREASE);
    }
}
