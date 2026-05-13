package com.example.registrasi.controller;

import com.example.registrasi.dto.StudentDto;
import com.example.registrasi.model.Student;
import com.example.registrasi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.listAllStudents());
        return "students";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("studentDto", new StudentDto());
        return "student-form";
    }

    @PostMapping
    public String createStudent(@Valid @ModelAttribute("studentDto") StudentDto studentDto,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "student-form";
        }

        Student student = new Student();
        student.setName(studentDto.getName());
        student.setNim(studentDto.getNim());
        student.setEmail(studentDto.getEmail());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setDateOfBirth(studentDto.getDateOfBirth());
        student.setAddress(studentDto.getAddress());
        student.setStatus(studentDto.getStatus());

        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setNim(student.getNim());
        dto.setEmail(student.getEmail());
        dto.setPhoneNumber(student.getPhoneNumber());
        dto.setDateOfBirth(student.getDateOfBirth());
        dto.setAddress(student.getAddress());
        dto.setStatus(student.getStatus());
        model.addAttribute("studentDto", dto);
        return "student-form";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute("studentDto") StudentDto studentDto,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "student-form";
        }

        Student student = new Student();
        student.setName(studentDto.getName());
        student.setNim(studentDto.getNim());
        student.setEmail(studentDto.getEmail());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setDateOfBirth(studentDto.getDateOfBirth());
        student.setAddress(studentDto.getAddress());
        student.setStatus(studentDto.getStatus());

        studentService.updateStudent(id, student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}
