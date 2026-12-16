import org.example.model.GameState;
import org.example.model.GameStatus;
import org.example.model.GuessResult;
import org.example.service.StandardGameRules;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StandardGameRulesTest {

    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int SECRET = 42;
    private static final int MAX_ATTEMPTS = 7;

    private StandardGameRules rules;
    private GameState state;

    @BeforeEach
    void setUp() {
        rules = new StandardGameRules();
        state = new GameState(MIN, MAX, SECRET, MAX_ATTEMPTS);
    }

    @Test
    void shouldReturnHigherWhenGuessIsLessThanSecret() {
        GuessResult result = rules.evaluateGuess(state, 20);

        assertEquals(GuessResult.HIGHER, result);
        assertEquals(GameStatus.IN_PROGRESS, state.getStatus());
        assertEquals(1, state.getAttemptsUsed());
    }

    @Test
    void shouldReturnLowerWhenGuessIsGreaterThanSecret() {
        GuessResult result = rules.evaluateGuess(state, 75);

        assertEquals(GuessResult.LOWER, result);
        assertEquals(GameStatus.IN_PROGRESS, state.getStatus());
        assertEquals(1, state.getAttemptsUsed());
    }

    @Test
    void shouldWinWhenGuessEqualsSecret() {
        GuessResult result = rules.evaluateGuess(state, SECRET);

        assertEquals(GuessResult.CORRECT, result);
        assertEquals(GameStatus.WON, state.getStatus());
        assertEquals(1, state.getAttemptsUsed());
    }

    @Test
    void shouldLoseWhenMaxAttemptsAreReachedWithoutGuessing() {
        GameState shortGameState = new GameState(MIN, MAX, SECRET, 2);

        GuessResult firstResult = rules.evaluateGuess(shortGameState, 10);
        assertEquals(GuessResult.HIGHER, firstResult);
        assertEquals(GameStatus.IN_PROGRESS, shortGameState.getStatus());

        GuessResult secondResult = rules.evaluateGuess(shortGameState, 90);
        assertEquals(GuessResult.LOWER, secondResult);
        assertEquals(GameStatus.LOST, shortGameState.getStatus());
        assertEquals(2, shortGameState.getAttemptsUsed());
    }

    @Test
    void shouldValidateGuessWithinBounds() {
        assertTrue(rules.isValidGuess(1, MIN, MAX));
        assertTrue(rules.isValidGuess(50, MIN, MAX));
        assertTrue(rules.isValidGuess(100, MIN, MAX));

        assertFalse(rules.isValidGuess(0, MIN, MAX));
        assertFalse(rules.isValidGuess(101, MIN, MAX));
    }
}