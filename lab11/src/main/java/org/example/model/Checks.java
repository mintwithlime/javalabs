package org.example.model;

public final class Checks {
    private Checks() {}

    public static double requirePositive(double value, String field) {
        if (value <= 0) {
            throw new ValidationException(field + " must be a positive number");
        }
        return value;
    }

    public static int requirePositive(int value, String field) {
        if (value <= 0) {
            throw new ValidationException(field + " must be a positive number");
        }
        return value;
    }

    public static double requireNonNegative(double value, String field) {
        if (value < 0) {
            throw new ValidationException(field + " must be a non-negative number");
        }
        return value;
    }

    public static int requireNonNegative(int value, String field) {
        if (value < 0) {
            throw new ValidationException(field + " must be a non-negative number");
        }
        return value;
    }

    public static int requirePosition(int value, String field) {
        if (value < 1) {
            throw new ValidationException(field + " must be at least 1");
        }
        return value;
    }

    public static String requireNonNullNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(field + " must not be blank");
        }
        return value;
    }

    public static <T> T requireNonNull(T value, String field) {
        if (value == null) {
            throw new ValidationException(field + " must not be null");
        }
        return value;
    }
}
