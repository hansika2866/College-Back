package com.example.CollegeManagement.service;

import com.example.CollegeManagement.model.StaffModel;
import com.example.CollegeManagement.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository repo;

    public StaffModel createStaff(StaffModel staff) {
        return repo.save(staff);
    }

    public List<StaffModel> getAllStaff() {
        return repo.findAll();
    }

    public Optional<StaffModel> getStaffById(String id) {
        return repo.findById(id);
    }
}