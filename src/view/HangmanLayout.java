package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HangmanLayout extends JPanel {

    private HangmanPanel hangmanPanel;
    private JTextField eingabe;

    public HangmanLayout(ActionListener controller) {
        this.setLayout(new BorderLayout());

        // oben: Hangman (füllt den ganzen freien Platz)
        hangmanPanel = new HangmanPanel();
        this.add(hangmanPanel, BorderLayout.CENTER);

        // unten: Eingabefeld, waagrecht zentriert
        JPanel unten = new JPanel();
        unten.setLayout(new FlowLayout(FlowLayout.CENTER));
        unten.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));   // 40 px Abstand zum unteren Rand = "bissi oben"

        Font schrift = new Font("Arial", Font.PLAIN, 20);

        eingabe = new JTextField(10);
        eingabe.setFont(schrift);
        eingabe.setHorizontalAlignment(SwingConstants.CENTER);
        eingabe.setActionCommand("Eingabe");
        eingabe.addActionListener(controller);   // Enter im Feld löst den Controller aus

        unten.add(eingabe);
        this.add(unten, BorderLayout.PAGE_END);
    }

    public HangmanPanel getHangmanPanel() {
        return hangmanPanel;
    }

    public String getEingabe() {
        return eingabe.getText();
    }

    public void clearEingabe() {
        eingabe.setText("");
    }
}