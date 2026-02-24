package main.java.kz.mycals.controller;

import main.java.kz.mycals.model.CalculatorService;
import main.java.kz.mycals.view.ConsoleView;

public class CalculatorController {
    private final CalculatorService model;
    private final ConsoleView view;

    public CalculatorController(CalculatorService model, ConsoleView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        boolean keepRunning = true;

        while (keepRunning) {
            view.displayMessage("\n--- Меню калькулятора ---");
            view.displayMessage("Введите 'exit' для выхода или нажмите Enter, чтобы продолжить:");

            String choice = view.readInput();
            if (choice.equalsIgnoreCase("exit")) {
                keepRunning = false;
                view.displayMessage("До встречи!");
                continue;
            }

            try {
                processCalculation();
            } catch (Exception e) {
                view.displayMessage("Ошибка: " + e.getMessage());
            }
        }
    }

       private void processCalculation() {
        view.displayMessage("Введите первое число:");
        double n1 = view.readDouble();

        view.displayMessage("Введите операцию (+, -, *, /):");
        String op = view.readInput();

        view.displayMessage("Введите второе число:");
        double n2 = view.readDouble();

        double result = model.calculate(n1, n2, op);
        view.displayMessage("Результат: " + result);
    }
}
