package view;

import javax.swing.*;
import java.awt.*;

public class RoundStatisticsView extends JPanel {

    private JLabel resultLabel;
    private JLabel correctLabel;
    private JLabel incorrectLabel;

    private JButton restartButton;
    private JButton repeatButton;
    private JButton menuButton;

    public RoundStatisticsView() {

        setLayout(new GridLayout(7, 1, 10, 10));

        add(new JLabel("Ergebnis", SwingConstants.CENTER));

        resultLabel = new JLabel("0 von 0", SwingConstants.CENTER);
        correctLabel = new JLabel("Richtig: 0", SwingConstants.CENTER);
        incorrectLabel = new JLabel("Falsch: 0", SwingConstants.CENTER);

        restartButton = new JButton("Neustart");
        repeatButton = new JButton("Falsche wiederholen");
        menuButton = new JButton("Hauptmenü");

        add(resultLabel);
        add(correctLabel);
        add(incorrectLabel);

        add(restartButton);
        add(repeatButton);
        add(menuButton);
    }

    public void showResult(int correct, int incorrect) {
        resultLabel.setText(correct + " von " + (correct + incorrect));
        correctLabel.setText("Richtig: " + correct);
        incorrectLabel.setText("Falsch: " + incorrect);
    }

    public JButton getRestartButton() {
        return restartButton;
    }

    public JButton getRepeatButton() {
        return repeatButton;
    }

    public JButton getMenuButton() {
        return menuButton;
    }
}
