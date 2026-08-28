package org.example.product_practice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.example.product_practice.model.QuantityType;
import org.example.product_practice.model.StockHistory;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockHistoryRes {

    @NotNull
    private Long id;

    @NotNull
    private Long beforeStock;

    @NotNull
    private Long quantity;

    @NotNull
    private Long afterStock;

    @NotNull
    private QuantityType type;

    @NotNull
    private LocalDateTime createdAt;

    public StockHistoryRes(StockHistory history) {
        this.id = history.getId();
        this.beforeStock = history.getBeforeStock();
        this.quantity = history.getQuantity();
        this.afterStock = history.getAfterStock();
        this.createdAt = history.getCreatedAt();
    }
}
