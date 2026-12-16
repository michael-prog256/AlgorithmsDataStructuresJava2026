package org.example.service;

import org.example.interfaces.GameRules;
import org.example.model.GameState;
import org.example.model.GameStatus;
import org.example.model.GuessResult;

public class StandardGameRules implements GameRules {

    public boolean isValidGuess(int guess, int min, int max) {
        return guess >= min && guess <= max;
    }

    public GuessResult evaluateGuess(GameState state, int guess) {
        state.incrementAttemptsUsed();

        int secret = state.getSecretNumber();
        GuessResult result;

        if (guess == secret) {
            result = GuessResult.CORRECT;
            state.setStatus(GameStatus.WON);
        } else {
            if (guess < secret) {
                result = GuessResult.HIGHER;
            } else {
                result = GuessResult.LOWER;
            }

            if (state.getAttemptsUsed() >= state.getMaxAttempts()) {
                state.setStatus(GameStatus.LOST);
            } else {
                state.setStatus(GameStatus.IN_PROGRESS);
            }
        }

        return result;
    }
}