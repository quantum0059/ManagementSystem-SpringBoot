package com.example.demo.controller;

import com.example.demo.model.ManagementModel;
import com.example.demo.service.ManagementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class ManagementController {

    private final ManagementService service;

    public ManagementController(ManagementService service) {
        this.service = service;
    }

    // Create employee
    @PostMapping
    public ManagementModel addEmployee(@Valid @RequestBody ManagementModel employee) {
        return service.addEmployee(employee);
    }

    // Get all employees
    @GetMapping
    public List<ManagementModel> getAllEmployees() {
        return service.getAllEmployees();
    }

    // Update employee
    @PutMapping("/{id}")
    public ManagementModel updateEmployee(
            @PathVariable String id,
             @RequestBody ManagementModel employee
    ) {
        return service.updateEmployee(id, employee);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable String id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
