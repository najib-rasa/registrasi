package com.example.registrasi;

import com.example.registrasi.dto.StudentDto;
import com.example.registrasi.util.AgeValidator;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class StudentDtoValidationTests {

    private static Validator validator;

    @BeforeAll
    static void setupValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void shutdownValidator() {
        validator = null;
    }

    @Test
    void shouldRejectInvalidName() {
        StudentDto dto = createValidStudentDto();
        dto.setName("Tom");

        Set<ConstraintViolation<StudentDto>> violations = validator.validate(dto);

        assertThat(violations)
            .anyMatch(v -> "name".equals(v.getPropertyPath().toString())
                && v.getMessage().contains("at least 4 characters"));
    }

    @Test
    void shouldRejectInvalidNim() {
        StudentDto dto = createValidStudentDto();
        dto.setNim("12345");

        Set<ConstraintViolation<StudentDto>> violations = validator.validate(dto);

        assertThat(violations)
            .anyMatch(v -> "nim".equals(v.getPropertyPath().toString())
                && v.getMessage().contains("exactly 10 digits"));
    }

    @Test
    void shouldRejectInvalidEmail() {
        StudentDto dto = createValidStudentDto();
        dto.setEmail("invalid-email");

        Set<ConstraintViolation<StudentDto>> violations = validator.validate(dto);

        assertThat(violations)
            .anyMatch(v -> "email".equals(v.getPropertyPath().toString())
                && v.getMessage().contains("valid email"));
    }

    @Test
    void shouldRejectInvalidPhone() {
        StudentDto dto = createValidStudentDto();
        dto.setPhoneNumber("123");

        Set<ConstraintViolation<StudentDto>> violations = validator.validate(dto);

        assertThat(violations)
            .anyMatch(v -> "phoneNumber".equals(v.getPropertyPath().toString())
                && v.getMessage().contains("valid phone number"));
    }

    @Test
    void shouldRejectUnderageDob() {
        LocalDate underage = LocalDate.now().minusYears(17);

        assertThat(AgeValidator.isValidAge(underage)).isFalse();
    }

    @Test
    void shouldRejectShortAddress() {
        StudentDto dto = createValidStudentDto();
        dto.setAddress("Short addr");

        Set<ConstraintViolation<StudentDto>> violations = validator.validate(dto);

        assertThat(violations)
            .anyMatch(v -> "address".equals(v.getPropertyPath().toString())
                && v.getMessage().contains("at least 15 characters"));
    }

    private StudentDto createValidStudentDto() {
        StudentDto dto = new StudentDto();
        dto.setName("Valid Name");
        dto.setNim("1234567890");
        dto.setEmail("test@example.com");
        dto.setPhoneNumber("+12345678901");
        dto.setDateOfBirth(LocalDate.now().minusYears(20));
        dto.setAddress("123 Main Street, Springfield");
        dto.setStatus("Pending");
        return dto;
    }
}
