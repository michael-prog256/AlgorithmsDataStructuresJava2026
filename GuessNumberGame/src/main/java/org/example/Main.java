package org.example;

import java.util.Scanner;
import org.example.interfaces.GameDisplay;
import org.example.interfaces.GameInput;
import org.example.interfaces.GameRules;
import org.example.interfaces.GuessPlayer;
import org.example.interfaces.NumberGenerator;
import org.example.service.ConsoleGameDisplay;
import org.example.service.ConsoleGameInput;
import org.example.service.HumanGuessPlayer;
import org.example.service.RandomNumberGenerator;
import org.example.service.StandardGameRules;

public class Main {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        NumberGenerator numberGenerator = new RandomNumberGenerator();
        GameInput gameInput = new ConsoleGameInput(scanner);
        GameDisplay gameDisplay = new ConsoleGameDisplay();
        GuessPlayer player = new HumanGuessPlayer(gameInput);
        GameRules gameRules = new StandardGameRules();

        GameController controller = new GameController(
                MIN_NUMBER,
                MAX_NUMBER,
                MAX_ATTEMPTS,
                numberGenerator,
                player,
                gameRules,
                gameDisplay
        );

        controller.playGame();
        scanner.close();
    }
}