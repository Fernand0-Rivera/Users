package com.test.userapi.Validation;

public class RFCValidator {

    public static boolean isValid(String rfc) {
        String regex = "^[A-Z]{4}\\d{6}[A-Z0-9]{3}$";
        return rfc != null && rfc.matches(regex);
    }
}