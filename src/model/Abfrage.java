package model;

import java.util.Arrays;
import java.util.Objects;

public class Abfrage {
    private int id;
    private String fragestellung;
    private String antwort;
    private int richtige;
    public Abfrage(String fragestellung, String antwort, int richtige) {
        id = idgenerator(fragestellung, antwort, richtige);
        this.fragestellung = fragestellung;
        this.antwort = antwort;
        this.richtige = richtige;
    }

    public int idgenerator(String fragestellung, String antwort, int richtige) {
        return Objects.hash(fragestellung, antwort, richtige);
    }

    public String getFragestellung() {
        return fragestellung;
    }

    public int getId() {
        return id;
    }

    public String getAntwort() {
        return antwort;
    }

    public int getRichtige() {
        return richtige;
    }
}
