package com.example.CollegeManagement.controller;

import com.example.CollegeManagement.model.StaffModel;
import com.example.CollegeManagement.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "*")
public class StaffController {

    @Autowired
    private StaffService service;

    @PostMapping
    public StaffModel createStaff(@RequestBody StaffModel staff) {
        return service.createStaff(staff);
    }

    @GetMapping
    public List<StaffModel> getStaff() {
        return service.getAllStaff();
    }

    @GetMapping("/{id}")
    public Optional<StaffModel> getStaffById(@PathVariable String id) {
        return service.getStaffById(id);
    }
}