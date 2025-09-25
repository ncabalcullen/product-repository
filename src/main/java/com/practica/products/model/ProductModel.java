package com.practica.products.model;


import com.practica.products.entity.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {
    private Integer id;
    private String name;
    private Double price;
    private Integer stock;
    private CategoryModel category;

}
