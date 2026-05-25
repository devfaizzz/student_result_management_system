package com.student.resultmanagement.service;

import com.student.resultmanagement.entity.Student;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Student operations.
 * Demonstrates abstraction — defines the contract without exposing implementation details.
 * Follows Interface Segregation Principle (ISP) from SOLID.
 */
public interface StudentService {

    // CRUD Operations
    List<Student> getAllStudents();

    Optional<Student> getStudentById(Long id);

    Student saveStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    // Search Operations
    List<Student> searchStudents(String keyword);

    List<Student> getStudentsByDepartment(String department);

    // Validation
    boolean isRollNumberExists(String rollNumber);

    boolean isEmailExists(String email);
}
