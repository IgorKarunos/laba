package org.example.laba.listener;

import org.example.laba.model.Matrix;

public class CalculateMinListener extends AbstractTextMatrixListener {
    private long min;

    @Override
    protected void initialization(Matrix matrix) {
        min = Long.MAX_VALUE;
    }

    @Override
    protected void nextStep(Matrix matrix, int i, int j) {
        long v = matrix.getValue(i, j);
        if (v < min) min = v;
    }

    @Override
    protected void finalization(Matrix matrix) {
        setText(String.valueOf(min));
    }
}
