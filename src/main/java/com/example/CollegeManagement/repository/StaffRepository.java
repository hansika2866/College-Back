package com.example.CollegeManagement.repository;

import com.example.CollegeManagement.model.StaffModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends MongoRepository<StaffModel, String> {
}