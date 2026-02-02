package com.example.demo.repository;

import com.example.demo.model.ManagementModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ManagementRepo extends MongoRepository<ManagementModel, String> {
}
//validation->springBoot jpa -> set of rules