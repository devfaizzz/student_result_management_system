package com.student.resultmanagement.repository;

import com.student.resultmanagement.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository (DAO) interface for Result entity.
 * Provides data access methods for managing student results.
 */
@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    // Find all results for a particular student
    List<Result> findByStudentId(Long studentId);

    // Find results by subject name
    List<Result> findBySubjectNameContainingIgnoreCase(String subjectName);

    // Find results by grade
    List<Result> findByGrade(String grade);

    // Find results by status (PASS/FAIL)
    List<Result> findByStatus(String status);

    // Delete all results for a student
    void deleteByStudentId(Long studentId);
}
