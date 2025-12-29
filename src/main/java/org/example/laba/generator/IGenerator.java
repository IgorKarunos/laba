package org.example.laba.generator;

public interface IGenerator {
    String getName();

    long getElement(int i, int j, int size);

    default String toStringName() {
        return getName();
    }
}
