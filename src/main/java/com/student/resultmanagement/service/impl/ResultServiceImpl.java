package com.student.resultmanagement.service.impl;

import com.student.resultmanagement.entity.Result;
import com.student.resultmanagement.repository.ResultRepository;
import com.student.resultmanagement.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the ResultService interface.
 * Handles business logic for result management including auto grade calculation.
 */
@Service
@Transactional
public class ResultServiceImpl implements ResultService {

    private final ResultRepository resultRepository;

    @Autowired
    public ResultServiceImpl(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    @Override
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    @Override
    public Optional<Result> getResultById(Long id) {
        return resultRepository.findById(id);
    }

    @Override
    public List<Result> getResultsByStudentId(Long studentId) {
        return resultRepository.findByStudentId(studentId);
    }

    @Override
    public Result saveResult(Result result) {
        result.calculateGrade(); // Auto-calculate grade before saving
        return resultRepository.save(result);
    }

    @Override
    public Result updateResult(Long id, Result updatedResult) {
        Result existing = resultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result not found with id: " + id));

        existing.setSubjectName(updatedResult.getSubjectName());
        existing.setMarksObtained(updatedResult.getMarksObtained());
        existing.setTotalMarks(updatedResult.getTotalMarks());
        existing.calculateGrade(); // Recalculate grade on update

        return resultRepository.save(existing);
    }

    @Override
    public void deleteResult(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result not found with id: " + id));
        resultRepository.delete(result);
    }
}
