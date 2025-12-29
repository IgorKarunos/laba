package org.example.laba.generator;

public class ZeroGenerator implements IGenerator {
    @Override
    public String getName() {
        return "Нулевая";
    }

    @Override
    public long getElement(int i, int j, int size) {
        return 0;
    }

    @Override
    public String toString() {
        return toStringName();
    }
}
