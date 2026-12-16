package org.example.interfaces;

import org.example.model.GameState;
import org.example.model.GuessResult;

public interface GameRules {

    boolean isValidGuess(int guess, int min, int max);

    GuessResult evaluateGuess(GameState state, int guess);
}