package za.ac.cput.util;

public class EmailValidation {
    public static void requireNotNullOrEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is null or empty");
        }
    }

    public static void requireNotNegative(int value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " is negative");
        }
    }

    public static void requireNotOver25Characters(int value, String fieldName) {
        if (value > 25) {
            throw new IllegalArgumentException(fieldName + " is over 25 characters");
        }
    }

    public static void requireNotOver3Characters(int value, String fieldName) {
        if (value > 3) {
            throw new IllegalArgumentException(fieldName + " is over 3 characters");
        }
    }

}
