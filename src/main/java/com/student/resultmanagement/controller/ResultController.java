package com.student.resultmanagement.controller;

import com.student.resultmanagement.entity.Result;
import com.student.resultmanagement.entity.Student;
import com.student.resultmanagement.service.ResultService;
import com.student.resultmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

/**
 * Spring MVC Controller for handling Result-related HTTP requests.
 * Manages adding, editing, and deleting results linked to a student.
 */
@Controller
@RequestMapping("/results")
public class ResultController {

    private final ResultService resultService;
    private final StudentService studentService;

    @Autowired
    public ResultController(ResultService resultService, StudentService studentService) {
        this.resultService = resultService;
        this.studentService = studentService;
    }

    /**
     * GET /results/add/{studentId} — Show form to add a result for a student
     */
    @GetMapping("/add/{studentId}")
    public String showAddResultForm(@PathVariable Long studentId, Model model, RedirectAttributes redirectAttributes) {
        Optional<Student> studentOpt = studentService.getStudentById(studentId);
        if (studentOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Student not found!");
            return "redirect:/students";
        }

        Result result = new Result();
        result.setStudent(studentOpt.get());

        model.addAttribute("result", result);
        model.addAttribute("student", studentOpt.get());
        model.addAttribute("pageTitle", "Add Result");
        return "results/form";
    }

    /**
     * POST /results/save/{studentId} — Save a result for a student
     */
    @PostMapping("/save/{studentId}")
    public String saveResult(@PathVariable Long studentId,
                             @Valid @ModelAttribute("result") Result result,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        Optional<Student> studentOpt = studentService.getStudentById(studentId);
        if (studentOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Student not found!");
            return "redirect:/students";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("student", studentOpt.get());
            model.addAttribute("pageTitle", result.getId() == null ? "Add Result" : "Edit Result");
            return "results/form";
        }

        try {
            result.setStudent(studentOpt.get());
            if (result.getId() == null) {
                resultService.saveResult(result);
                redirectAttributes.addFlashAttribute("successMessage", "Result added successfully!");
            } else {
                resultService.updateResult(result.getId(), result);
                redirectAttributes.addFlashAttribute("successMessage", "Result updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
        }

        return "redirect:/students/view/" + studentId;
    }

    /**
     * GET /results/edit/{id} — Show form to edit an existing result
     */
    @GetMapping("/edit/{id}")
    public String showEditResultForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return resultService.getResultById(id)
                .map(result -> {
                    model.addAttribute("result", result);
                    model.addAttribute("student", result.getStudent());
                    model.addAttribute("pageTitle", "Edit Result");
                    return "results/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Result not found!");
                    return "redirect:/students";
                });
    }

    /**
     * GET /results/delete/{id}/{studentId} — Delete a result
     */
    @GetMapping("/delete/{id}/{studentId}")
    public String deleteResult(@PathVariable Long id, @PathVariable Long studentId,
                               RedirectAttributes redirectAttributes) {
        try {
            resultService.deleteResult(id);
            redirectAttributes.addFlashAttribute("successMessage", "Result deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting result: " + e.getMessage());
        }
        return "redirect:/students/view/" + studentId;
    }
}
