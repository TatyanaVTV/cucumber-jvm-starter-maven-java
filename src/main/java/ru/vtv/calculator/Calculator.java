package ru.vtv.calculator;

import static java.lang.String.format;

public class Calculator {
    public static int MIN_ALLOWED_VALUE = -1000;
    public static int MAX_ALLOWED_VALUE = 1000;

    public static double add(double a, double b) {
        validate(a);
        return a + b;
    }

    public static double subtract(double a, double b) {
        validate(a);
        return a - b;
    }

    public static double multiply(double a, double b) {
        validate(a);
        return a * b;
    }

    public static double divide(double a, double b) {
        validate(a);
        validate(b);
        if (b == 0.00) throw new ArithmeticException("Деление на ноль недопустимо!");
        return a / b;
    }

    public static double power(double base, int exponent) {
        validate(base);
        if (exponent < 0) {
            throw new IllegalArgumentException("Степень должна быть неотрицательной!");
        }
        var result = 1.0;
        for (var i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    public static double sqrt(double value) {
        validate(value);
        if (value < 0) {
            throw new IllegalArgumentException("Невозможно извлечь корень из отрицательного числа");
        }
        return Math.sqrt(value);
    }

    private static void validate(double value) {
        if (value < MIN_ALLOWED_VALUE || value > MAX_ALLOWED_VALUE) {
            throw new IllegalArgumentException(
                    format("Недопустимое значения, разрешено от %d до %d!", MIN_ALLOWED_VALUE, MAX_ALLOWED_VALUE)
            );
        }
    }
}
