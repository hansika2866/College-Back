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
@Document(collection = "staff")
public class StaffModel {
    @Id
    private String id;
    private String staffId;
    private String name;
    private String dept;
    private String designation;
}