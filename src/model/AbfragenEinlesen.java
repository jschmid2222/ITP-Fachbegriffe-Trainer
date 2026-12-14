package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;

import static java.nio.file.Files.readString;

public class AbfragenEinlesen {
    public static Abfrage[] einlesen(String filename) {
        try {
            String text = readString(Path.of(filename));

            Abfrage[] abfragen = new Gson().fromJson(text, Abfrage[].class);
            if (abfragen == null) {          // leere Datei
                return new Abfrage[0];
            }

            for (Abfrage a : abfragen) {
                a.berechneId();
            }
            return abfragen;

        } catch (IOException e) {
            System.out.println("Datei konnte nicht gelesen werden: " + e.getMessage());
            return new Abfrage[0];
        }
    }
}
