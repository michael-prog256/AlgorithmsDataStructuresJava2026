package org.example.service;

import java.util.Scanner;
import org.example.interfaces.GameInput;

public class ConsoleGameInput implements GameInput {

    private final Scanner scanner;

    public ConsoleGameInput(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Введіть коректне ціле число: ");
            }
        }
    }
}