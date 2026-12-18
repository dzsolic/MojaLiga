package model;

import java.io.Serializable;

public class KupPar implements Serializable {
    private Ekipa ekipa1;
    private Ekipa ekipa2;
    private Utakmica prva;
    private Utakmica uzvrat;
    private Ekipa pobjednikPenala;

    public KupPar(Utakmica prva, Utakmica uzvrat) {
        this.prva = prva;
        this.uzvrat = uzvrat;
        this.ekipa1 = prva.getDomaci();
        this.ekipa2 = prva.getGost();
    }

    public int getGolovi1() {
        int g = prva.getGolDomaci();
        if (uzvrat != null) g += uzvrat.getGolGost();
        return g;
    }

    public int getGolovi2() {
        int g = prva.getGolGost();
        if (uzvrat != null) g += uzvrat.getGolDomaci();
        return g;
    }

    public boolean sveOdigrano() {
        return prva.isOdigrana() && (uzvrat == null || uzvrat.isOdigrana());
    }

    public boolean zavrsen() {
        if (!sveOdigrano()) return false;
        return getGolovi1() != getGolovi2() || pobjednikPenala != null;
    }

    public Ekipa getPobjednik() {
        if (!zavrsen()) return null;
        if (getGolovi1() > getGolovi2()) return ekipa1;
        if (getGolovi1() < getGolovi2()) return ekipa2;
        return pobjednikPenala;
    }

    public Ekipa getEkipa1() { return ekipa1; }
    public Ekipa getEkipa2() { return ekipa2; }
    public Utakmica getPrva() { return prva; }
    public Utakmica getUzvrat() { return uzvrat; }
    public Ekipa getPobjednikPenala() { return pobjednikPenala; }
    public void setPobjednikPenala(Ekipa e) { this.pobjednikPenala = e; }

    @Override
    public String toString() {
        return ekipa1 + " " + getGolovi1() + " : " + getGolovi2() + " " + ekipa2;
    }
}
