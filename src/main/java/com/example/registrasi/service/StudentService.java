package com.example.registrasi.service;

import com.example.registrasi.model.Student;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface StudentService {

    List<Student> listAllStudents();

    Student findById(Long id);

    Student saveStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    Student registerStudent(Student student);

    List<Student> searchByName(String name);

    Optional<Student> searchByNim(String nim);

    Student verifyStudent(Long id);

    Student rejectStudent(Long id);

    Map<String, Long> getDashboardStats();
}
