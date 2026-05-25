package com.student.resultmanagement.service;

import com.student.resultmanagement.entity.Result;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Result operations.
 * Defines the business contract for managing student results.
 */
public interface ResultService {

    List<Result> getAllResults();

    Optional<Result> getResultById(Long id);

    List<Result> getResultsByStudentId(Long studentId);

    Result saveResult(Result result);

    Result updateResult(Long id, Result result);

    void deleteResult(Long id);
}
