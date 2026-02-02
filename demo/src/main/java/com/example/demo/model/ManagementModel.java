package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "employees")
public class ManagementModel {

    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private double salary;
    private LocalDate joiningDate;
    private boolean active;
}
