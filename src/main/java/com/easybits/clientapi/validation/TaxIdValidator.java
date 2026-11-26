package com.easybits.clientapi.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TaxIdValidator implements ConstraintValidator<ValidTaxId, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true; // Handled by @NotBlank
        }

        String digits = value.replaceAll("\\D", "");
        if (digits.length() != 11) {
            return false;
        }

        // Reject sequences of identical digits (e.g., 00000000000, 11111111111)
        if (digits.chars().distinct().count() == 1) {
            return false;
        }

        try {
            int firstCheckDigit = calculateCheckDigit(digits, 9, 10);
            int secondCheckDigit = calculateCheckDigit(digits, 10, 11);

            return firstCheckDigit == Character.getNumericValue(digits.charAt(9))
                    && secondCheckDigit == Character.getNumericValue(digits.charAt(10));
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private int calculateCheckDigit(String digits, int length, int initialWeight) {
        int sum = 0;
        int weight = initialWeight;
        for (int i = 0; i < length; i++) {
            sum += Character.getNumericValue(digits.charAt(i)) * weight--;
        }
        int remainder = 11 - (sum % 11);
        return (remainder == 10 || remainder == 11) ? 0 : remainder;
    }
}
