package utils;

import enums.UserType;
import enums.Category;

public class InputValidator {
    
    // Validate email format
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    // Validate phone number (10 digits)
    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        String phoneRegex = "^[0-9]{10}$";
        return phone.matches(phoneRegex);
    }
    
    // Validate ISBN (10 or 13 digits)
    public static boolean isValidISBN(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return false;
        }
        String isbnRegex = "^[0-9]{10}$|^[0-9]{13}$";
        return isbn.matches(isbnRegex);
    }
    
    // Validate non-empty string
    public static boolean isValidString(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    // Validate positive integer
    public static boolean isValidPositiveInteger(String str) {
        try {
            int value = Integer.parseInt(str);
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // Validate user type input
    public static UserType parseUserType(String input) {
        try {
            return UserType.valueOf(input.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    // Validate category input
    public static Category parseCategory(String input) {
        try {
            return Category.valueOf(input.toUpperCase().replace(" ", "_"));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    // Validate menu choice
    public static boolean isValidMenuChoice(String input, int min, int max) {
        try {
            int choice = Integer.parseInt(input);
            return choice >= min && choice <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
