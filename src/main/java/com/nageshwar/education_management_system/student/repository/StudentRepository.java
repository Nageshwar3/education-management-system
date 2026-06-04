 package com.nageshwar.education_management_system.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nageshwar.education_management_system.student.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {


// Search Student By Name
List<Student> findByStudentNameContainingIgnoreCase(
        String studentName);


}

