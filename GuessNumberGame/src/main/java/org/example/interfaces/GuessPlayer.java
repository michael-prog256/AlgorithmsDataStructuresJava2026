package org.example.interfaces;

import org.example.model.GuessResult;

public interface GuessPlayer {

    int makeGuess(int min, int max, GuessResult lastResult);
}