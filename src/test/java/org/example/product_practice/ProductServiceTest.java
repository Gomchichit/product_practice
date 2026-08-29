package org.example.product_practice;

import jakarta.transaction.Transactional;
import org.example.product_practice.dto.ProductRes;
import org.example.product_practice.dto.StockReq;
import org.example.product_practice.dto.StockRes;
import org.example.product_practice.exception.IllegalQuantityInputException;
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
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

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

    @Test
    void 재고보다_많이_감소하면_실패하고_이력이_생성되지_않는다() {
        // given
        Product product = productRepository.save(new Product("상품1", 1000L, 5L));
        StockReq req = StockReq.builder()
                .quantity(10L)
                .build();

        // when & then
        assertThatThrownBy(() ->productService.decreaseStock(product.getId(), req))
                .isInstanceOf(IllegalQuantityInputException.class);

        // 재고가 변경되지 않았는지 확인
        Product savedProduct = productRepository.findById(product.getId()).orElseThrow();

        assertThat(savedProduct.getStock()).isEqualTo(5L);

        // 이력이 생성되지 않았는지 확인
        List<StockHistory> histories = stockHistoryRepository.findByProduct(product);

        assertThat(histories.size()).isEqualTo(0);

    }
}
