package com.practica.products.controller;

import com.practica.products.model.CategoryModel;
import com.practica.products.request.CreateCategoryRequest;
import com.practica.products.request.UpdateCategoryRequest;
import com.practica.products.service.CategoryService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("")
    public ResponseEntity<List<CategoryModel>> createCategory(@Valid @RequestBody List<CreateCategoryRequest> request ){
        return ResponseEntity.ok(categoryService.saveCategory(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryModel> updateCategory(@PathVariable(name = "id")  Integer id , @Valid @RequestBody UpdateCategoryRequest request){
        return ResponseEntity.ok(categoryService.updateCategory(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CategoryModel> deleteCategory(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(categoryService.deleteCategory(id));
    }

    @GetMapping("")
    public ResponseEntity<List<CategoryModel>> getAllCategories(){
        return ResponseEntity.ok(categoryService.findAllCategories());
    }

    @GetMapping("/id")
    public ResponseEntity<CategoryModel> getCategory(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(categoryService.findCategoryById(id));
    }


    }
