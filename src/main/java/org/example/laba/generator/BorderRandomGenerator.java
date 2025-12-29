package org.example.laba.generator;

import java.util.Random;

public class BorderRandomGenerator implements IGenerator {
    private final Random rnd = new Random();

    @Override
    public String getName() {
        return "Случайная по краям";
    }

    @Override
    public long getElement(int i, int j, int size) {
        boolean isBorder = (i == 0 || j == 0 || i == size - 1 || j == size - 1);
        return isBorder ? rnd.nextInt(100) : 0;
    }

    @Override
    public String toString() {
        return toStringName();
    }
}
