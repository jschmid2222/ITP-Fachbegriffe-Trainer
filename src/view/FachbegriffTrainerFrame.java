package view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class FachbegriffTrainerFrame extends JFrame implements HauptmenueFrame{

    private HauptmenueLayout hL;

    public FachbegriffTrainerFrame(ActionListener aL, int richtige, int falsche, int unbeantwortete) {
        super("Vocable Trainer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 300);
        hL = new HauptmenueLayout(aL, richtige, falsche, unbeantwortete);
        this.add(hL);
    }


}
