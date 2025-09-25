package com.practica.products.service;


import com.practica.products.model.ProductModel;
import com.practica.products.request.CreateProductRequest;
import com.practica.products.request.UpdateProductRequest;

import java.util.List;

public interface ProductService {
    ProductModel findProductById (Integer id);
    List<ProductModel> findAllProducts();

    List<ProductModel> saveProduct(List<CreateProductRequest> request);

    ProductModel deleteProductById(Integer id);

    ProductModel updateProductById(Integer id, UpdateProductRequest request);
}
