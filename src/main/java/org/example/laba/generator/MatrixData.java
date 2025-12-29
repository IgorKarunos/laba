package org.example.laba.generator;

public class MatrixData {
    public static final IGenerator[] GENERATORS = {
            new RandomGenerator(),
            new ZeroGenerator(),
            new IdentityGenerator(),
            new DiagonalGenerator(),
            new BorderRandomGenerator()
    };

    private MatrixData() {
    }
}
