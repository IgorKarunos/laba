package org.example.laba.listener;

import org.example.laba.model.Matrix;

public class CalculateMaxListener extends AbstractTextMatrixListener {
    private long max;

    @Override
    protected void initialization(Matrix matrix) {
        max = Long.MIN_VALUE;
    }

    @Override
    protected void nextStep(Matrix matrix, int i, int j) {
        long v = matrix.getValue(i, j);
        if (v > max) max = v;
    }

    @Override
    protected void finalization(Matrix matrix) {
        setText(String.valueOf(max));
    }
}
