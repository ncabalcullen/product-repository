package com.practica.products.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductRequest {

    private String name;

    @Positive(message = "El precio debe ser positivo")
    private Double price;
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;
}
