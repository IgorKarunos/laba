package org.example.laba.ui;

import org.example.laba.listener.IMatrixListener;
import org.example.laba.model.Matrix;

import javax.swing.*;
import java.awt.*;

public class DisplayMatrixListener extends JTextArea implements IMatrixListener {

    public DisplayMatrixListener() {
        setEditable(false);
        setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }

    @Override
    public void matrixUpdated(Matrix matrix) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < matrix.getSize(); i++) {
            for (int j = 0; j < matrix.getSize(); j++) {
                sb.append(String.format("%4d", matrix.getValue(i, j)));
            }
            sb.append('\n');
        }
        setText(sb.toString());
    }
}
