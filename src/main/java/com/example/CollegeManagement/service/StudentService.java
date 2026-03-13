package com.example.CollegeManagement.service;

import com.example.CollegeManagement.model.StudentModel;
import com.example.CollegeManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public StudentModel createStudent(StudentModel student) {
        return repo.save(student);
    }

    public List<StudentModel> getAllStudents() {
        return repo.findAll();
    }

    public Optional<StudentModel> getStudentById(String id) {
        return repo.findById(id);
    }
}