package com.student.resultmanagement.repository;

import com.student.resultmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository (DAO) interface for Student entity.
 * Extends JpaRepository to inherit CRUD operations via Hibernate ORM.
 * Demonstrates the DAO pattern — data access logic is separated from business logic.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by roll number
    Optional<Student> findByRollNumber(String rollNumber);

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Search students by name (case-insensitive partial match)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Find students by department
    List<Student> findByDepartment(String department);

    // Find students by semester
    List<Student> findBySemester(Integer semester);

    // Custom JPQL query to search students by name or roll number
    @Query("SELECT s FROM Student s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(s.rollNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> searchStudents(@Param("keyword") String keyword);
}
