package org.example.laba.generator;

public class IdentityGenerator implements IGenerator {
    @Override
    public String getName() {
        return "Единичная";
    }

    @Override
    public long getElement(int i, int j, int size) {
        return i == j ? 1 : 0;
    }

    @Override
    public String toString() {
        return toStringName();
    }
}
