package org.example.laba.generator;

public class DiagonalGenerator implements IGenerator {
    @Override
    public String getName() {
        return "Диагональная";
    }

    @Override
    public long getElement(int i, int j, int size) {
        return i == j ? (i + 1) : 0;
    }

    @Override
    public String toString() {
        return toStringName();
    }
}
