package org.example.laba.generator;

import java.util.Random;

public class RandomGenerator implements IGenerator {
    private final Random rnd = new Random();

    @Override
    public String getName() {
        return "Случайная";
    }

    @Override
    public long getElement(int i, int j, int size) {
        return rnd.nextInt(100);
    }

    @Override
    public String toString() {
        return toStringName();
    }
}
