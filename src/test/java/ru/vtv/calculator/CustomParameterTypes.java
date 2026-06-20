package ru.vtv.calculator;

import io.cucumber.java.ParameterType;

public class CustomParameterTypes {
    public static final String NUMBER_PATTERN =
        "-?\\d+(?:\\.\\d+)?|\\{\\{(?:MAX|MIN|MAX_PLUS_1|MIN_MINUS_1)\\}\\}";

    @ParameterType(name = "number", value = NUMBER_PATTERN)
    public Double number(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null");
        }
        return switch (value) {
            case "{{MAX}}" -> (double) Calculator.MAX_ALLOWED_VALUE;
            case "{{MIN}}" -> (double) Calculator.MIN_ALLOWED_VALUE;
            case "{{MAX_PLUS_1}}" -> Calculator.MAX_ALLOWED_VALUE + 1.00;
            case "{{MIN_MINUS_1}}" -> Calculator.MIN_ALLOWED_VALUE - 1.00;
            default -> Double.parseDouble(value);
        };
    }
}
