package chast1;

import javax.swing.*;
import java.awt.*;

// ПР3, часть 1, задание 1: табло матча AC Milan – Real Madrid.
public class Zadanie1 {

    static int milan = 0;    // голы Милана
    static int madrid = 0;   // голы Мадрида

    public static void main(String[] args) {
        JFrame frame = new JFrame("Матч");                 // окно
        frame.setLayout(new GridLayout(5, 1));             // 5 строк друг под другом

        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        JLabel result = new JLabel("Result: 0 X 0");
        JLabel scorer = new JLabel("Last Scorer: N/A");
        JLabel winner = new JLabel("Winner: DRAW");

        // нажали на кнопку Милана
        milanButton.addActionListener(e -> {
            milan++;
            result.setText("Result: " + milan + " X " + madrid);
            scorer.setText("Last Scorer: AC Milan");
            winner.setText("Winner: " + whoWins());
        });

        // нажали на кнопку Мадрида
        madridButton.addActionListener(e -> {
            madrid++;
            result.setText("Result: " + milan + " X " + madrid);
            scorer.setText("Last Scorer: Real Madrid");
            winner.setText("Winner: " + whoWins());
        });

        frame.add(milanButton);
        frame.add(madridButton);
        frame.add(result);
        frame.add(scorer);
        frame.add(winner);

        frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);                             // показать окно
    }

    static String whoWins() {
        if (milan > madrid) return "AC Milan";
        if (madrid > milan) return "Real Madrid";
        return "DRAW";
    }
}
