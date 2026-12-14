package view;

import view.HangmanLayout;

import javax.swing.*;

public class Testhangman {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hangman-Test");
        HangmanLayout layout = new HangmanLayout(e -> {
            System.out.println("Eingabe: " + e.getActionCommand());
        });
        layout.getHangmanPanel().setFehler(10);   // 0 bis 6 ausprobieren

        frame.add(layout);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}