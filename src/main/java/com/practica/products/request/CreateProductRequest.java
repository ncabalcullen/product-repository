package com.practica.products.request;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequest {

    @NotNull
    private String name;
    @NotNull
    private Double price;
    private Integer stock;
    @NotNull
    private Integer category;

}
