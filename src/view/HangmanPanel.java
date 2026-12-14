package view;

import javax.swing.*;
import java.awt.*;

public class HangmanPanel extends JPanel {

    private int fehler = 0;   // 0 bis 6

    public HangmanPanel() {
        this.setBackground(Color.WHITE);
    }

    public void setFehler(int fehler) {
        this.fehler = fehler;
        repaint();   // neu zeichnen
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(4));
        g2.setColor(Color.BLACK);

        int w = getWidth();
        int h = getHeight();

        // Galgen
        int boden = h - 140;
        int mastX = w / 2 - 60;
        int oben = 120;
        int armX = w / 2 + 40;



        // Männchen
        int kopfD = 40;
        int kopfY = oben + 30;
        int koerperY = kopfY + kopfD;
        int koerperEnde = koerperY + 70;

        if (fehler >= 1) g2.drawLine(mastX - 60, boden, mastX + 60, boden);   // Boden
        if (fehler >= 2) g2.drawLine(mastX, boden, mastX, oben);              // Mast
        if (fehler >= 3) g2.drawLine(mastX, oben, armX, oben);                // Querbalken
        if (fehler >= 4) g2.drawLine(armX, oben, armX, oben + 30);            // Seil
        if (fehler >= 5) g2.drawOval(armX - kopfD / 2, kopfY, kopfD, kopfD);                       // Kopf
        if (fehler >= 6) g2.drawLine(armX, koerperY, armX, koerperEnde);                           // Körper
        if (fehler >= 7) g2.drawLine(armX, koerperY + 15, armX - 30, koerperY + 45);               // linker Arm
        if (fehler >= 8) g2.drawLine(armX, koerperY + 15, armX + 30, koerperY + 45);               // rechter Arm
        if (fehler >= 9) g2.drawLine(armX, koerperEnde, armX - 25, koerperEnde + 45);              // linkes Bein
        if (fehler >= 10) g2.drawLine(armX, koerperEnde, armX + 25, koerperEnde + 45);              // rechtes Bein
    }
}