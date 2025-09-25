package com.practica.products.service.implementation;

import com.practica.products.entity.Category;
import com.practica.products.entity.Department;
import com.practica.products.entity.Product;
import com.practica.products.model.ProductModel;
import com.practica.products.repository.CategoryRepository;
import com.practica.products.repository.ProductRepository;
import com.practica.products.request.CreateProductRequest;
import com.practica.products.request.UpdateProductRequest;
import com.practica.products.service.CategoryService;
import com.practica.products.service.DepartmentService;
import com.practica.products.service.ProductService;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImplementation implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private CategoryService categoryService;

    @Override
    public ProductModel findProductById (Integer id){
        try{
            var productEntity = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));
            return mapProductEntityToProductModel(productEntity);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductModel> findAllProducts(){
        var list = productRepository.findAll();

        return list.stream().map(this::mapProductEntityToProductModel).toList();

    }



    @Override
   public List<ProductModel> saveProduct(List<CreateProductRequest> request){
            return request.stream().map(product ->{
                var productToSave = mapRequestToEntity(product);
                productRepository.save(productToSave);
                return new ProductModel(productToSave.getId(), productToSave.getName(), productToSave.getPrice(),productToSave.getStock(), categoryService.mapCategoryEntityToModel(productToSave.getCategory()));
            }).toList();
    }

    @Override
    public ProductModel deleteProductById(Integer id){
        try{
            var productToDelete = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));
            productRepository.delete(productToDelete);
            return mapProductEntityToProductModel(productToDelete);
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductModel updateProductById(Integer id, UpdateProductRequest request) {

            var productToUpdate = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));
            if (request.getName() != null) {productToUpdate.setName(request.getName());}
            if (request.getPrice() != null) {productToUpdate.setPrice(request.getPrice());}
            if (request.getStock() != null) {productToUpdate.setStock(request.getStock());}

            var savedProduct = productRepository.save(productToUpdate);
            return mapProductEntityToProductModel(savedProduct);
    }

    private Product mapRequestToEntity(CreateProductRequest request) {
        var category = categoryService.findCategoryEntityById(request.getCategory());
        return Product.builder()
                .name(request.getName())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();
    }
    private ProductModel mapProductEntityToProductModel(Product productEntity ) {
        var categoryModel =  categoryService.mapCategoryEntityToModel(productEntity.getCategory());
        return ProductModel.builder()
                .id(productEntity.getId())
                .price(productEntity.getPrice())
                .stock(productEntity.getStock())
                .name(productEntity.getName())
                .category(categoryModel).build();

    }

}
