package orderprocessing.domain;

import java.util.Objects;

public record Cpf(String digits) {

    private static final int LENGTH = 11;

    public Cpf {
        Objects.requireNonNull(digits, "CPF must not be null");
        digits = digits.replaceAll("[.\\-\\s]", "");
        if (!digits.matches("\\d{" + LENGTH + "}")) {
            throw new IllegalArgumentException("CPF must have " + LENGTH + " digits");
        }
        if (digits.chars().distinct().count() == 1) {
            throw new IllegalArgumentException("CPF cannot have all digits equal");
        }
        if (checkDigit(digits, 9) != digitAt(digits, 9) || checkDigit(digits, 10) != digitAt(digits, 10)) {
            throw new IllegalArgumentException("CPF check digits don't match");
        }
    }

    public static Cpf of(String value) {
        return new Cpf(value);
    }

    public String formatted() {
        return "%s.%s.%s-%s".formatted(
                digits.substring(0, 3), digits.substring(3, 6), digits.substring(6, 9), digits.substring(9));
    }

    @Override
    public String toString() {
        return "***.%s.%s-**".formatted(digits.substring(3, 6), digits.substring(6, 9));
    }

    private static int checkDigit(String digits, int length) {
        int sum = 0;
        for (int position = 0; position < length; position++) {
            sum += digitAt(digits, position) * (length + 1 - position);
        }
        int remainder = sum % 11;
        return remainder < 2 ? 0 : 11 - remainder;
    }

    private static int digitAt(String digits, int position) {
        return digits.charAt(position) - '0';
    }
}
