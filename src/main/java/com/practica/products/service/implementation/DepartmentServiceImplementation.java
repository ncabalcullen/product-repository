package com.practica.products.service.implementation;

import com.practica.products.entity.Department;
import com.practica.products.model.DepartmentModel;
import com.practica.products.repository.DepartmentRepository;
import com.practica.products.request.CreateDepartmentRequest;
import com.practica.products.request.UpdateDepartmentRequest;
import com.practica.products.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImplementation implements DepartmentService {

    @Autowired
    DepartmentRepository departmentRepository;

    @Override
    public DepartmentModel findDepartmentById(Integer id) {
         var departmentToFind = departmentRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontró el departamento"));
         return mapDepartmentEntityToModel(departmentToFind);
    }

    @Override
    public Department findDepartmentEntityById(Integer id) {
        return  departmentRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontró el departamento"));

    }

    @Override
    public List<DepartmentModel> findAllDepartments() {
        var allDepartments = departmentRepository.findAll();
        return  allDepartments.stream().map(this::mapDepartmentEntityToModel).toList();
    }

    @Override
    public List<DepartmentModel> saveDepartment(List<CreateDepartmentRequest> request){
        return request.stream().map(department -> {
            Department newDepartment = mapDepartmentRequestToEntity(department);
            departmentRepository.save(newDepartment);
            return new DepartmentModel(newDepartment.getName());
        }).toList();
    }

    @Override
    public DepartmentModel updateDepartment(Integer id, UpdateDepartmentRequest request) {
        var departmentToUpdate = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontrò el departamento") );
        if (request.getName() != null) {
            departmentToUpdate.setName(request.getName());
            departmentRepository.save(departmentToUpdate);
        }

        return mapDepartmentEntityToModel(departmentToUpdate);
    }

    @Override
    public DepartmentModel deleteDepartment(Integer id) {
        departmentRepository.delete(findDepartmentEntityById(id));
        return mapDepartmentEntityToModel(findDepartmentEntityById(id));
    }


    public DepartmentModel mapDepartmentEntityToModel(Department department){
        return DepartmentModel.builder()
                .name(department.getName()).build();
    }

    public Department mapDepartmentRequestToEntity(CreateDepartmentRequest request){
        return Department.builder().name(request.getName()).build();
    }
}