package org.example.model;

public class GameState {

    private final int min;
    private final int max;
    private final int secretNumber;
    private final int maxAttempts;
    private int attemptsUsed;
    private GameStatus status;

    public GameState(int min, int max, int secretNumber, int maxAttempts) {
        this.min = min;
        this.max = max;
        this.secretNumber = secretNumber;
        this.maxAttempts = maxAttempts;
        this.attemptsUsed = 0;
        this.status = GameStatus.IN_PROGRESS;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public void incrementAttemptsUsed() {
        this.attemptsUsed++;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public int getAttemptsLeft() {
        return maxAttempts - attemptsUsed;
    }
}