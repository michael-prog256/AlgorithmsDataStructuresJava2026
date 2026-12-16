package org.example;

import org.example.interfaces.GameDisplay;
import org.example.interfaces.GameRules;
import org.example.interfaces.GuessPlayer;
import org.example.interfaces.NumberGenerator;
import org.example.model.GameState;
import org.example.model.GameStatus;
import org.example.model.GuessResult;

public class GameController {

    private final int min;
    private final int max;
    private final int maxAttempts;
    private final NumberGenerator numberGenerator;
    private final GuessPlayer player;
    private final GameRules gameRules;
    private final GameDisplay display;

    public GameController(
            int min,
            int max,
            int maxAttempts,
            NumberGenerator numberGenerator,
            GuessPlayer player,
            GameRules gameRules,
            GameDisplay display
    ) {
        this.min = min;
        this.max = max;
        this.maxAttempts = maxAttempts;
        this.numberGenerator = numberGenerator;
        this.player = player;
        this.gameRules = gameRules;
        this.display = display;
    }

    public void playGame() {
        int secretNumber = numberGenerator.generate(min, max);
        GameState state = new GameState(min, max, secretNumber, maxAttempts);
        GuessResult lastResult = null;

        display.showWelcome(min, max, maxAttempts);

        while (state.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.print("Ваш варіант (" + min + ".." + max + "): ");
            int guess = player.makeGuess(min, max, lastResult);

            if (!gameRules.isValidGuess(guess, min, max)) {
                display.showInvalidInput(min, max);
                continue;
            }

            GuessResult result = gameRules.evaluateGuess(state, guess);
            lastResult = result;

            if (state.getStatus() == GameStatus.IN_PROGRESS) {
                display.showHint(result, state.getAttemptsLeft());
            }
        }

        display.showResult(state.getStatus(), state.getSecretNumber(), state.getAttemptsUsed());
    }
}