package service;

import model.*;
import java.util.*;

public class Izvlacenje {
    private Ekipa slobodna;

    public List<Utakmica> izvuciKolo(List<Ekipa> ekipe, int kolo) {
        List<Ekipa> miksano = new ArrayList<>(ekipe);
        Collections.shuffle(miksano);
        slobodna = null;
        if (miksano.size() % 2 != 0) {
            slobodna = miksano.remove(miksano.size() - 1);
        }
        List<Utakmica> rezultat = new ArrayList<>();
        for (int i = 0; i < miksano.size(); i += 2) {
            rezultat.add(new Utakmica(miksano.get(i), miksano.get(i + 1), kolo));
        }
        return rezultat;
    }

    public Ekipa getSlobodna() { return slobodna; }
}
