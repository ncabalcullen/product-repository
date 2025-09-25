package com.practica.products.service;

import com.practica.products.entity.Department;
import com.practica.products.model.DepartmentModel;
import com.practica.products.request.CreateDepartmentRequest;
import com.practica.products.request.UpdateDepartmentRequest;

import java.util.List;

public interface DepartmentService{

    List<DepartmentModel> saveDepartment(List<CreateDepartmentRequest> request);
    DepartmentModel updateDepartment(Integer id, UpdateDepartmentRequest request);
    DepartmentModel deleteDepartment(Integer id);
    DepartmentModel findDepartmentById(Integer id);
    List<DepartmentModel> findAllDepartments();
    Department findDepartmentEntityById(Integer id);
    DepartmentModel mapDepartmentEntityToModel(Department department);
    Department mapDepartmentRequestToEntity(CreateDepartmentRequest request);
    }
