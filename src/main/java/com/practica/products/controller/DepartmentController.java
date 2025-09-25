package com.practica.products.controller;

import com.practica.products.model.DepartmentModel;
import com.practica.products.request.CreateDepartmentRequest;
import com.practica.products.request.UpdateDepartmentRequest;
import com.practica.products.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Controller
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping("")
    public ResponseEntity<List<DepartmentModel>> createDepartment(@Valid @RequestBody List<CreateDepartmentRequest> request){
        return ResponseEntity.ok(departmentService.saveDepartment(request));
    }

    @GetMapping("")
    public ResponseEntity<List<DepartmentModel>> getAllDepartments(){
        return ResponseEntity.ok(departmentService.findAllDepartments());
    }

   @GetMapping("/{id}")
   public ResponseEntity<DepartmentModel> getDepartments(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(departmentService.findDepartmentById(id));
   }

   @PutMapping("/{id}")
    public ResponseEntity<DepartmentModel> updateDepartment(@PathVariable(name = "id") Integer id, @Valid @RequestBody UpdateDepartmentRequest request){
        return ResponseEntity.ok(departmentService.updateDepartment(id, request));
   }
   @DeleteMapping("/{id}")
    public ResponseEntity<DepartmentModel> deleteDepartment(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(departmentService.deleteDepartment(id));
   }
}
