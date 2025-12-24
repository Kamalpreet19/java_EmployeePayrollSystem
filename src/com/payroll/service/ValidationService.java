
package com.payroll.service;
import java.util.*;
import java.util.regex.*;
public class ValidationService {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z ]{3,}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[6-9][0-9]{9}$");

    public List<String> validateAll(String name, String email, String phone,
                                    double basicPay, double allowance, double deduction) {
        List<String> errors = new ArrayList<>();
        if (name == null || name.trim().isEmpty()) {
            errors.add("Name is required.");
        } else {
            Matcher m = NAME_PATTERN.matcher(name.trim());
            if (!m.matches()) {
                errors.add("Invalid Name (only letters & spaces, min 3 characters).");
            }
        }
        if (email == null || email.trim().isEmpty()) {
            errors.add("Email is required.");
        } else {
            Matcher m = EMAIL_PATTERN.matcher(email.trim());
            if (!m.matches()) {
                errors.add("Invalid Email format.");
            }
        }
        if (phone == null || phone.trim().isEmpty()) {
            errors.add("Phone number is required.");
        } else {
            Matcher m = PHONE_PATTERN.matcher(phone.trim());
            if (!m.matches()) {
                errors.add("Invalid Phone (must be 10 digits starting with 6-9).");
            }
        }
        if (basicPay < 0) errors.add("Basic Pay cannot be negative.");
        if (allowance < 0) errors.add("Allowance cannot be negative.");
        if (deduction < 0) errors.add("Deduction cannot be negative.");

        return errors;
    }
}
