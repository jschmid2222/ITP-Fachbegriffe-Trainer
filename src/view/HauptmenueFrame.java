package view;

import javax.swing.*;

public interface HauptmenueFrame {

    int RICHTIGE_ANTWORTEN = 0;
    int FALSCHE_ANTWORTEN = 1;
    int UNBEANTWORTETE_ANTWORTEN = 2;

    boolean setStatistik(int feld, int anzahl);
}
