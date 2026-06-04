 package com.nageshwar.education_management_system.student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long studentId;

private String studentName;

private String email;

private String course;

private String phone;

private String address;


}

