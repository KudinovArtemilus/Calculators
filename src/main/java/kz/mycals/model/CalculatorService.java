package main.java.kz.mycals.model;

public class CalculatorService {
    public double calculate(double a, double b, String operator) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Деление на ноль!");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operator);
        };
    }
}

