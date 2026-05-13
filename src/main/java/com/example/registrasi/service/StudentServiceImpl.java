package com.example.registrasi.service;

import com.example.registrasi.exception.ResourceNotFoundException;
import com.example.registrasi.model.Student;
import com.example.registrasi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Student> listAllStudents() {
        return repository.findAll();
    }

    @Override
    public Student findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    @Override
    public Student saveStudent(Student student) {
        if (student.getEmail() != null && repository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered.");
        }
        student.setCreatedAt(LocalDateTime.now());
        return repository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = findById(id);
        existing.setName(updatedStudent.getName());
        existing.setNim(updatedStudent.getNim());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPhoneNumber(updatedStudent.getPhoneNumber());
        existing.setDateOfBirth(updatedStudent.getDateOfBirth());
        existing.setAddress(updatedStudent.getAddress());
        existing.setStatus(updatedStudent.getStatus());
        return repository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Student registerStudent(Student student) {
        // Validate unique email
        if (repository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered.");
        }
        // Validate unique nim
        if (repository.findByNim(student.getNim()).isPresent()) {
            throw new IllegalArgumentException("NIM already exists: " + student.getNim());
        }
        student.setStatus("Pending");
        return saveStudent(student);
    }

    @Override
    public List<Student> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Optional<Student> searchByNim(String nim) {
        return repository.findByNim(nim);
    }

    @Override
    public Student verifyStudent(Long id) {
        Student student = findById(id);
        student.setStatus("Verified");
        return repository.save(student);
    }

    @Override
    public Student rejectStudent(Long id) {
        Student student = findById(id);
        student.setStatus("Rejected");
        return repository.save(student);
    }

    @Override
    public Map<String, Long> getDashboardStats() {
        Map<String, Long> stats = new HashMap<>();
        long total = repository.count();
        long verified = repository.countByStatus("Verified");
        long pending = repository.countByStatus("Pending");
        stats.put("totalStudents", total);
        stats.put("verifiedStudents", verified);
        stats.put("pendingStudents", pending);
        return stats;
    }
}
