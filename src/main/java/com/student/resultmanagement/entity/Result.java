package com.student.resultmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Result entity representing a student's result for a particular subject.
 * Has a Many-to-One relationship with the Student entity.
 * Grade is auto-calculated based on marks obtained — demonstrating polymorphic behavior.
 */
@Entity
@Table(name = "results")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Subject name is required")
    @Column(name = "subject_name", nullable = false)
    private String subjectName;

    @NotNull(message = "Marks obtained is required")
    @Min(value = 0, message = "Marks cannot be negative")
    @Max(value = 100, message = "Marks cannot exceed 100")
    @Column(name = "marks_obtained", nullable = false)
    private Integer marksObtained;

    @Column(name = "total_marks", nullable = false)
    private Integer totalMarks = 100;

    @Column(nullable = false)
    private String grade;

    @Column(nullable = false)
    private String status; // PASS or FAIL

    // Many Results belong to One Student (Many-to-One relationship)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // Default constructor
    public Result() {
    }

    // Parameterized constructor
    public Result(String subjectName, Integer marksObtained, Student student) {
        this.subjectName = subjectName;
        this.marksObtained = marksObtained;
        this.totalMarks = 100;
        this.student = student;
        calculateGrade();
    }

    /**
     * Calculates the grade based on marks obtained.
     * This method demonstrates business logic encapsulated within the entity.
     */
    public void calculateGrade() {
        if (this.marksObtained == null) {
            this.grade = "N/A";
            this.status = "N/A";
            return;
        }

        double percentage = (this.marksObtained * 100.0) / this.totalMarks;

        if (percentage >= 90) {
            this.grade = "A+";
        } else if (percentage >= 80) {
            this.grade = "A";
        } else if (percentage >= 70) {
            this.grade = "B+";
        } else if (percentage >= 60) {
            this.grade = "B";
        } else if (percentage >= 50) {
            this.grade = "C";
        } else if (percentage >= 40) {
            this.grade = "D";
        } else {
            this.grade = "F";
        }

        this.status = percentage >= 40 ? "PASS" : "FAIL";
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public Integer getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(Integer marksObtained) {
        this.marksObtained = marksObtained;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Result{" +
                "id=" + id +
                ", subjectName='" + subjectName + '\'' +
                ", marksObtained=" + marksObtained +
                ", totalMarks=" + totalMarks +
                ", grade='" + grade + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
