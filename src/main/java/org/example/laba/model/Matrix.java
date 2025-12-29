package org.example.laba.model;

import org.example.laba.generator.IGenerator;
import org.example.laba.listener.IMatrixListener;

import java.util.ArrayList;
import java.util.List;

public class Matrix {
    private final int size;
    private final long[][] contents;
    private IGenerator generator;
    private final List<IMatrixListener> listeners = new ArrayList<>();

    public Matrix(int size) {
        this.size = size;
        this.contents = new long[size][size];
    }

    public int getSize() {
        return size;
    }

    public void setGenerator(IGenerator generator) {
        this.generator = generator;
    }

    public long getValue(int i, int j) {
        return contents[i][j];
    }

    public void addListener(IMatrixListener l) {
        if (l != null) listeners.add(l);
    }

    public void update() {
        if (generator == null) return;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                contents[i][j] = generator.getElement(i, j, size);
            }
        }
        notifyAboutUpdate();
    }

    private void notifyAboutUpdate() {
        for (IMatrixListener l : listeners) {
            l.matrixUpdated(this);
        }
    }
}
