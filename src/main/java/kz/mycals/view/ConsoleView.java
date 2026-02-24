package main.java.kz.mycals.view;

import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public String readInput() {
        return scanner.nextLine();
    }

    public double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.println("Ошибка! Введите число:");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // Очистка буфера
        return value;
    }
}

