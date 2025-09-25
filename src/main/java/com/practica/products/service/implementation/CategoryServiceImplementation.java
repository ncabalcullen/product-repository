package com.practica.products.service.implementation;

import com.practica.products.entity.Category;
import com.practica.products.entity.Department;
import com.practica.products.model.CategoryModel;
import com.practica.products.model.DepartmentModel;
import com.practica.products.repository.CategoryRepository;
import com.practica.products.repository.DepartmentRepository;
import com.practica.products.request.CreateCategoryRequest;
import com.practica.products.request.UpdateCategoryRequest;
import com.practica.products.service.CategoryService;
import com.practica.products.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImplementation implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DepartmentService departmentService;

    @Override
    public List<CategoryModel> saveCategory(List<CreateCategoryRequest> request){
        return request.stream().map(category ->{
            var categoryToSave = mapRequestToEntity(category);
            categoryRepository.save(categoryToSave);
            return new CategoryModel(categoryToSave.getName(), departmentService.mapDepartmentEntityToModel(categoryToSave.getDepartment()));
        }).toList();
    }


    @Override
    public CategoryModel updateCategory(UpdateCategoryRequest request, Integer id) {
        Category categoryToUpdate = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Categorìa no encontrada"));
        if (request.getName() != null) {
            categoryToUpdate.setName(request.getName());
        }
        if (request.getDepartment() != null) {
                categoryToUpdate.setDepartment(departmentService.findDepartmentEntityById(id));
        }
        categoryRepository.save(categoryToUpdate);
        return mapCategoryEntityToModel(categoryToUpdate);

    }

    @Override
    public CategoryModel findCategoryById(Integer id) {
        return mapCategoryEntityToModel(categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("No se encontro la categoria")));
    }

    @Override
    public Category findCategoryEntityById(Integer id) {
        return categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("No se encontro la categoria"));
    }

    @Override
    public List<CategoryModel> findAllCategories() {
        var categories = categoryRepository.findAll();
        return categories.stream().map(this::mapCategoryEntityToModel).toList();
    }

    @Override
    public CategoryModel deleteCategory(Integer id) {
        var categoryToDelete = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Categoria no encontrada"));

        categoryRepository.delete(categoryToDelete);

        return mapCategoryEntityToModel(categoryToDelete);

    }


    public CategoryModel mapCategoryEntityToModel(Category category){
        var departmentModel = departmentService.mapDepartmentEntityToModel(category.getDepartment());
        return CategoryModel.builder()
                .name(category.getName())
                .department(departmentModel)
                .build();
    }

    public Category mapRequestToEntity(CreateCategoryRequest request) {
        var departmentEntity = departmentRepository.findById(request.getDepartment()).orElseThrow(()-> new RuntimeException("No se encontrò el departamento"));
        return Category.builder()
                .name(request.getName())
                .department(departmentEntity).build();
    }

}
