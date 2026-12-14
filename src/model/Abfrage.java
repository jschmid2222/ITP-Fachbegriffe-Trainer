package model;

import java.util.Arrays;
import java.util.Objects;

public class Abfrage {
    private int id;
    private String fragestellung;
    private String[] antworten;
    private int richtige;
    public Abfrage() {
        id = Objects.hash(fragestellung, Arrays.hashCode(antworten), richtige);
        this.fragestellung = fragestellung;
        this.antworten = antworten;
        this.richtige = richtige;
    }
}
