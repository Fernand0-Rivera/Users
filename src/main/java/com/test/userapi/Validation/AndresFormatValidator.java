package com.test.userapi.Validation;

public class AndresFormatValidator {
    public static boolean isValid(String phone) {
        String cleanPhone = phone.replaceAll("[^\\d]", "");

        return cleanPhone.matches("^\\d{10,13}$");
    }
}