package org.project.validations;

import java.util.regex.Pattern;

public final class emailValidator {
    private static final Pattern SIMPLE_EMAIL = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private emailValidator() {}

    public static boolean isValid(String email) {
        if (email == null) return false;
        return SIMPLE_EMAIL.matcher(email.trim()).matches();
    }
}
