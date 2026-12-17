package model;

import java.io.Serializable;

public class Ekipa implements Serializable {
    private String naziv;

    public Ekipa(String naziv) {
        this.naziv = naziv;
    }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    @Override
    public String toString() { return naziv; }
}