package com.practica.products.service;

import com.practica.products.entity.Category;
import com.practica.products.entity.Department;
import com.practica.products.model.CategoryModel;
import com.practica.products.request.CreateCategoryRequest;
import com.practica.products.request.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {

    List<CategoryModel> saveCategory(List<CreateCategoryRequest> request);
    CategoryModel updateCategory(UpdateCategoryRequest request, Integer id);
    CategoryModel findCategoryById(Integer id);
    List<CategoryModel> findAllCategories ();
    CategoryModel deleteCategory (Integer id);
    Category mapRequestToEntity(CreateCategoryRequest request);
    CategoryModel mapCategoryEntityToModel(Category category);
    Category findCategoryEntityById(Integer id);
    }
