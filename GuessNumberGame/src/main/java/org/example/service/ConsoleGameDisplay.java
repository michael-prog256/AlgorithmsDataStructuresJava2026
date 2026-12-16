package org.example.service;

import org.example.interfaces.GameDisplay;
import org.example.model.GameStatus;
import org.example.model.GuessResult;

public class ConsoleGameDisplay implements GameDisplay {

    @Override
    public void showWelcome(int min, int max, int maxAttempts) {
        System.out.println("=== Гра \"Вгадай число\" ===");
        System.out.println("Загадано число від " + min + " до " + max + ".");
        System.out.println("Кількість спроб: " + maxAttempts);
        System.out.println();
    }

    @Override
    public void showHint(GuessResult result, int attemptsLeft) {
        if (result == GuessResult.HIGHER) {
            System.out.println("Загадане число БІЛЬШЕ. Залишилось спроб: " + attemptsLeft);
        } else if (result == GuessResult.LOWER) {
            System.out.println("Загадане число МЕНШЕ. Залишилось спроб: " + attemptsLeft);
        }
    }

    @Override
    public void showInvalidInput(int min, int max) {
        System.out.println("Число має бути в межах від " + min + " до " + max + ". Спробуйте ще раз.");
    }

    @Override
    public void showResult(GameStatus status, int secretNumber, int attemptsUsed) {
        System.out.println();
        if (status == GameStatus.WON) {
            System.out.println("Вітаю! Ви вгадали число " + secretNumber + " за " + attemptsUsed + " спроб(и).");
        } else if (status == GameStatus.LOST) {
            System.out.println("Спроби закінчились. Ви програли. Загадане число було: " + secretNumber);
        }
    }
}