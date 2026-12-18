package model;

import java.io.Serializable;

public class Utakmica implements Serializable {
    private Ekipa domaci;
    private Ekipa gost;
    private int golDomaci;
    private int golGost;
    private boolean odigrana;
    private int kolo;

    public Utakmica(Ekipa domaci, Ekipa gost, int kolo) {
        this.domaci = domaci;
        this.gost = gost;
        this.kolo = kolo;
    }

    public void unesiRezultat(int golDomaci, int golGost) {
        this.golDomaci = golDomaci;
        this.golGost = golGost;
        this.odigrana = true;
    }

    public Ekipa getDomaci() { return domaci; }
    public Ekipa getGost() { return gost; }
    public int getGolDomaci() { return golDomaci; }
    public int getGolGost() { return golGost; }
    public boolean isOdigrana() { return odigrana; }
    public int getKolo() { return kolo; }

    @Override
    public String toString() {
        String rez = odigrana ? golDomaci + " : " + golGost : "-";
        return domaci + " " + rez + " " + gost;
    }
}
