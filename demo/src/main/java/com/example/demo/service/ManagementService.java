package com.example.demo.service;

import com.example.demo.model.ManagementModel;
import com.example.demo.repository.ManagementRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagementService {

    private final ManagementRepo repository;

    public ManagementService(ManagementRepo repository) {
        this.repository = repository;
    }

    // Add employee
    public ManagementModel addEmployee(ManagementModel employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<ManagementModel> getAllEmployees() {
        return repository.findAll();
    }

    // Update employee
    public ManagementModel updateEmployee(String id, ManagementModel employee) {
        ManagementModel existingEmployee =
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("No employee found"));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());
        existingEmployee.setActive(employee.isActive());

        return repository.save(existingEmployee);
    }

    // Delete employee
    public void deleteEmployee(String id) {
        ManagementModel existingEmployee =
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("No employee found"));

        repository.delete(existingEmployee);
    }
}
