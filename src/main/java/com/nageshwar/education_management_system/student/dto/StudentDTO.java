 package com.nageshwar.education_management_system.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDTO {


private Long studentId;

@NotBlank(message = "Student name is required")
private String studentName;

@Email(message = "Invalid email format")
@NotBlank(message = "Email is required")
private String email;

@NotBlank(message = "Course is required")
private String course;

@NotBlank(message = "Phone is required")
private String phone;

@NotBlank(message = "Address is required")
private String address;


}

