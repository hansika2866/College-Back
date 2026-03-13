package com.example.CollegeManagement.controller;

import com.example.CollegeManagement.model.StudentModel;
import com.example.CollegeManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public StudentModel createStudent(@RequestBody StudentModel student) {
        return service.createStudent(student);
    }

    @GetMapping
    public List<StudentModel> getStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Optional<StudentModel> getStudentById(@PathVariable String id) {
        return service.getStudentById(id);
    }
}