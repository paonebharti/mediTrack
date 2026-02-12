package com.airtribe.meditrack.util;

public class Validator {

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }

    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone must be 10 digits");
        }
    }

    public static void validateAge(int age) {
        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age");
        }
    }

    public static void validateFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
    }
}