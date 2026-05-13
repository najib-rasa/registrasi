package com.example.registrasi.util;

import java.time.LocalDate;
import java.time.Period;

public class AgeValidator {

    private static final int MINIMUM_AGE = 18;

    /**
     * Validates if the person is at least 18 years old based on date of birth.
     * Returns false if the age is less than 18 (invalid).
     *
     * @param dateOfBirth the date of birth
     * @return true if age >= 18, false otherwise
     */
    public static boolean isValidAge(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            return false;
        }
        LocalDate today = LocalDate.now();
        Period period = Period.between(dateOfBirth, today);
        return period.getYears() >= MINIMUM_AGE;
    }
}