package main.java.kz.mycals;

import main.java.kz.mycals.controller.CalculatorController;
import main.java.kz.mycals.model.CalculatorService;
import main.java.kz.mycals.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        CalculatorService model = new CalculatorService();
        ConsoleView view = new ConsoleView();

        CalculatorController controller = new CalculatorController(model, view);
        controller.run();
    }
}

