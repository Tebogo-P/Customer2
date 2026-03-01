package za.ac.cput.util;

import java.util.regex.Pattern;

public class EmailValidator {
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    public static void validate(String email) {
        EmailValidation.requireNotNullOrEmpty(email, "Email");

        if (!PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException(email + " is not a valid email address");
        }
    }
}
