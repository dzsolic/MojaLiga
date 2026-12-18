package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class KupKolo implements Serializable {
    private int broj;
    private Ekipa slobodna;
    private List<KupPar> parovi = new ArrayList<>();

    public KupKolo(int broj, Ekipa slobodna) {
        this.broj = broj;
        this.slobodna = slobodna;
    }

    public void dodaj(KupPar p) { parovi.add(p); }

    public boolean zavrseno() {
        for (KupPar p : parovi) {
            if (!p.zavrsen()) return false;
        }
        return true;
    }

    public int getBroj() { return broj; }
    public Ekipa getSlobodna() { return slobodna; }
    public List<KupPar> getParovi() { return parovi; }
}
