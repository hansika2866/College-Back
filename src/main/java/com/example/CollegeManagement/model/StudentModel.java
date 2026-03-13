package com.example.CollegeManagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "students")
public class StudentModel {
    @Id
    private String id;
    private String reg;
    private String name;
    private String roll;
    private String course;
    private String cgpa;
}