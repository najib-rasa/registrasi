package com.example.registrasi.controller;

import com.example.registrasi.model.Student;
import com.example.registrasi.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class AdminController {

    private final StudentService studentService;

    public AdminController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/admin/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("students", studentService.listAllStudents());
        model.addAttribute("stats", studentService.getDashboardStats());
        return "admin-dashboard";
    }

    @GetMapping("/admin/search")
    public String searchStudents(@RequestParam(value = "q", required = false) String query,
                                 Model model) {
        List<Student> students = new ArrayList<>();
        boolean searchPerformed = query != null && !query.trim().isEmpty();

        if (searchPerformed) {
            students.addAll(studentService.searchByName(query.trim()));
            Optional<Student> nimResult = studentService.searchByNim(query.trim());
            nimResult.ifPresent(candidate -> {
                if (students.stream().noneMatch(student -> student.getId().equals(candidate.getId()))) {
                    students.add(candidate);
                }
            });
        }

        model.addAttribute("students", students);
        model.addAttribute("query", query);
        model.addAttribute("stats", studentService.getDashboardStats());
        model.addAttribute("searchPerformed", searchPerformed);
        return "admin-dashboard";
    }

    @PostMapping("/admin/verify/{id}")
    public String verifyStudent(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.verifyStudent(id);
            redirectAttributes.addFlashAttribute("message", "Student verified successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/reject/{id}")
    public String rejectStudent(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.rejectStudent(id);
            redirectAttributes.addFlashAttribute("message", "Student rejected successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }
}
