package com.example.registrasi.controller;

import com.example.registrasi.dto.StudentDto;
import com.example.registrasi.model.Student;
import com.example.registrasi.service.StudentService;
import com.example.registrasi.util.AgeValidator;
import com.example.registrasi.util.CaptchaGenerator;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrationController {

    private final StudentService studentService;

    public RegistrationController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model, HttpSession session) {
        model.addAttribute("studentDto", new StudentDto());
        model.addAttribute("captchaText", generateAndStoreCaptcha(session));
        return "register";
    }

    @GetMapping("/refresh-captcha")
    @ResponseBody
    public String refreshCaptcha(HttpSession session) {
        return generateAndStoreCaptcha(session);
    }

    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("studentDto") StudentDto studentDto,
                                  BindingResult bindingResult,
                                  @RequestParam(value = "captcha", required = false) String captcha,
                                  HttpSession session,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        String captchaText = (String) session.getAttribute("captcha");
        if (captchaText == null) {
            captchaText = generateAndStoreCaptcha(session);
        }
        model.addAttribute("captchaText", captchaText);

        if (bindingResult.hasErrors()) {
            return "register";
        }

        // Validate age
        if (!AgeValidator.isValidAge(studentDto.getDateOfBirth())) {
            bindingResult.rejectValue("dateOfBirth", "error.studentDto", "Student must be at least 18 years old");
            return "register";
        }

        // Validate captcha
        String sessionCaptcha = (String) session.getAttribute("captcha");
        if (captcha == null || sessionCaptcha == null || !captcha.trim().equalsIgnoreCase(sessionCaptcha)) {
            model.addAttribute("captchaError", "Invalid captcha");
            model.addAttribute("captchaText", generateAndStoreCaptcha(session));
            return "register";
        }

        try {
            Student student = new Student();
            student.setName(studentDto.getName());
            student.setNim(studentDto.getNim());
            student.setEmail(studentDto.getEmail());
            student.setPhoneNumber(studentDto.getPhoneNumber());
            student.setDateOfBirth(studentDto.getDateOfBirth());
            student.setAddress(studentDto.getAddress());
            student.setStatus(studentDto.getStatus());

            studentService.registerStudent(student);
            redirectAttributes.addFlashAttribute("message", "Registration successful! Please wait for verification.");
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("email", "error.studentDto", e.getMessage());
            model.addAttribute("captchaText", generateAndStoreCaptcha(session));
            return "register";
        }
    }

    @GetMapping("/success")
    public String showSuccessPage() {
        return "success";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    private String generateAndStoreCaptcha(HttpSession session) {
        String captchaText = CaptchaGenerator.generateCaptchaText(6);
        session.setAttribute("captcha", captchaText);
        return captchaText;
    }
}