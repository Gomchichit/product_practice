package org.example.product_practice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductCreateReq {

    @NotBlank
    private String name;

    @Min(1)
    @NotNull
    private Long price;

    @Min(0)
    @NotNull
    private Long stock;
}
