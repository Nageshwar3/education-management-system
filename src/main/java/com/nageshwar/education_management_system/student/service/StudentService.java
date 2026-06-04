package com.nageshwar.education_management_system.student.service;

import java.util.List;

import com.nageshwar.education_management_system.student.dto.StudentDTO;

public interface StudentService {


// Add Student
StudentDTO addStudent(StudentDTO studentDTO);

// Get All Students
List<StudentDTO> getAllStudents();

// Get Student By Id
StudentDTO getStudentById(Long id);

// Update Student
StudentDTO updateStudent(Long id, StudentDTO studentDTO);

// Delete Student
void deleteStudent(Long id);

// Search Student
List<StudentDTO> searchStudents(String studentName);

// Sort Students
List<StudentDTO> sortStudents(String field);


}

