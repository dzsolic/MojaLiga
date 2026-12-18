package model;

import java.io.Serializable;

public class Strijelac implements Serializable {
    private String ime;
    private Ekipa ekipa;
    private int golovi;

    public Strijelac(String ime, Ekipa ekipa) {
        this.ime = ime;
        this.ekipa = ekipa;
    }

    public void dodajGol() { golovi++; }
    public void ukloniGol() { if (golovi > 0) golovi--; }

    public String getIme() { return ime; }
    public Ekipa getEkipa() { return ekipa; }
    public int getGolovi() { return golovi; }
}
