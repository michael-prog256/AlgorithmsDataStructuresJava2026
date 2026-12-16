package org.example.service;

import java.util.Random;
import org.example.interfaces.NumberGenerator;

public class RandomNumberGenerator implements NumberGenerator {

    private final Random random;

    public RandomNumberGenerator() {
        this.random = new Random();
    }

    @Override
    public int generate(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }
}