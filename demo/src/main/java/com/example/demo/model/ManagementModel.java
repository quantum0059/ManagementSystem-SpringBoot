package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;


import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "employees")
public class ManagementModel {

    @Id
    private String id;

    @NotBlank (message= "name cannot be null")
    private String name;

    @Email
    @NotBlank
    private String email;
    private String phone;
    private String department;
    private String designation;

    @Min(1000)
    @Max(500000)
    private double salary;
    private LocalDate joiningDate;
    private boolean active;
}
