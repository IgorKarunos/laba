package org.example.laba.app;

import org.example.laba.generator.IGenerator;
import org.example.laba.generator.MatrixData;
import org.example.laba.listener.*;
import org.example.laba.model.Matrix;
import org.example.laba.ui.DisplayMatrixListener;

import javax.swing.*;
import java.awt.*;

public class MatrixPatternsApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MatrixPatternsApp().startUi());
    }

    private void startUi() {
        Matrix matrix = new Matrix(10);
        matrix.setGenerator(MatrixData.GENERATORS[0]);

        JFrame frame = new JFrame("Паттерны: Strategy + Observer + Template Method");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JComboBox<IGenerator> combo = new JComboBox<>(MatrixData.GENERATORS);
        combo.setSelectedIndex(0);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Тип матрицы: "));
        top.add(combo);
        frame.add(top, BorderLayout.NORTH);

        DisplayMatrixListener matrixView = new DisplayMatrixListener();
        matrixView.setBorder(BorderFactory.createTitledBorder("Matrix"));

        JPanel right = new JPanel(new GridLayout(0, 1, 6, 6));
        right.setPreferredSize(new Dimension(220, 0));
        right.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 0));

        AbstractTextMatrixListener sum = new CalculateSumListener();
        sum.setBorder(BorderFactory.createTitledBorder("Sum"));

        AbstractTextMatrixListener trace = new CalculateTraceListener();
        trace.setBorder(BorderFactory.createTitledBorder("Trace"));

        AbstractTextMatrixListener max = new CalculateMaxListener();
        max.setBorder(BorderFactory.createTitledBorder("Max"));

        AbstractTextMatrixListener min = new CalculateMinListener();
        min.setBorder(BorderFactory.createTitledBorder("Min"));

        right.add(sum);
        right.add(trace);
        right.add(max);
        right.add(min);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(new JScrollPane(matrixView), BorderLayout.CENTER);
        center.add(right, BorderLayout.EAST);

        frame.add(center, BorderLayout.CENTER);

        matrix.addListener(matrixView);
        matrix.addListener(sum);
        matrix.addListener(trace);
        matrix.addListener(max);
        matrix.addListener(min);

        combo.addActionListener(e -> {
            IGenerator gen = (IGenerator) combo.getSelectedItem();
            matrix.setGenerator(gen);
            matrix.update();
        });

        matrix.update();

        frame.setSize(900, 520);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
