package com.practica.products.controller;

import com.practica.products.model.ProductModel;
import com.practica.products.request.CreateProductRequest;
import com.practica.products.request.UpdateProductRequest;
import com.practica.products.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductModel> findProductById(@PathVariable("id") Integer id) {

        return ResponseEntity.ok(productService.findProductById(id));

    }

    @PostMapping("")
    public ResponseEntity<List<ProductModel>> createProduct(@Valid @RequestBody List<CreateProductRequest> request) {

        return ResponseEntity.ok(productService.saveProduct(request));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductModel>> getAllProducts() {
        return ResponseEntity.ok(productService.findAllProducts());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductModel> deleteProductById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(productService.deleteProductById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductModel> updateProductById(@PathVariable("id") Integer id, @Valid @RequestBody UpdateProductRequest request) {
        return ResponseEntity.ok(productService.updateProductById(id, request));

    }

}
