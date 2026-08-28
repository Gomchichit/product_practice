package org.example.product_practice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class StockHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    private Long beforeStock;

    private Long quantity;

    private Long afterStock;

    @Enumerated(EnumType.STRING)
    private QuantityType type;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public StockHistory(Product product, Long beforeStock, Long quantity, QuantityType type) {
        this.product = product;
        this.beforeStock = beforeStock;
        this.quantity = quantity;
        this.afterStock = product.getStock();
        this.type = type;
    }
}
