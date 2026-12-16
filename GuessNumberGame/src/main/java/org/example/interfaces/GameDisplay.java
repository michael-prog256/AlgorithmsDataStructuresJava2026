package org.example.interfaces;

import org.example.model.GameStatus;
import org.example.model.GuessResult;

public interface GameDisplay {

    void showWelcome(int min, int max, int maxAttempts);

    void showHint(GuessResult result, int attemptsLeft);

    void showInvalidInput(int min, int max);

    void showResult(GameStatus status, int secretNumber, int attemptsUsed);
}