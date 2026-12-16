package org.example.service;

import org.example.interfaces.GameInput;
import org.example.interfaces.GuessPlayer;
import org.example.model.GuessResult;

public class HumanGuessPlayer implements GuessPlayer {

    private final GameInput input;

    public HumanGuessPlayer(GameInput input) {
        this.input = input;
    }

    @Override
    public int makeGuess(int min, int max, GuessResult lastResult) {
        return input.readInt();
    }
}