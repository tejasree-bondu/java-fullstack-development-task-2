package com.softnexius.util;
import java.util.regex.Pattern;
public class ValidationUtil {
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String PHONE_REGEX =
            "^[0-9]{10}$";
    public static boolean isValidName(String name) {
        return name != null &&
                name.trim().length() >= 2 &&
                name.trim().length() <= 50;
    }
    public static boolean isValidEmail(String email) {
        return email != null &&
                Pattern.matches(EMAIL_REGEX, email);
    }
    public static boolean isValidPhone(String phone) {

        if (phone == null || phone.trim().isEmpty()) {
            return true;
        }
        return Pattern.matches(PHONE_REGEX, phone);
    }
}