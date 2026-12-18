package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Turnir implements Serializable {
    private String naziv;
    private String sport;
    private boolean kup;
    private boolean uzvratne;
    private int bodoviPobjeda = 3;
    private int bodoviNerijeseno = 1;
    private int bodoviPoraz = 0;
    private List<Ekipa> ekipe = new ArrayList<>();
    private List<Utakmica> utakmice = new ArrayList<>();
    private List<KupKolo> kupKola = new ArrayList<>();
    private List<Strijelac> strijelci = new ArrayList<>();

    public Turnir(String naziv, String sport, boolean kup, boolean uzvratne) {
        this.naziv = naziv;
        this.sport = sport;
        this.kup = kup;
        this.uzvratne = uzvratne;
    }

    public void dodajEkipu(Ekipa e) { ekipe.add(e); }
    public void dodajUtakmicu(Utakmica u) { utakmice.add(u); }

    public void setBodovi(int pobjeda, int nerijeseno, int poraz) {
        this.bodoviPobjeda = pobjeda;
        this.bodoviNerijeseno = nerijeseno;
        this.bodoviPoraz = poraz;
    }

    public String getNaziv() { return naziv; }
    public String getSport() { return sport; }
    public boolean isKup() { return kup; }
    public boolean isUzvratne() { return uzvratne; }
    public int getBodoviPobjeda() { return bodoviPobjeda; }
    public int getBodoviNerijeseno() { return bodoviNerijeseno; }
    public int getBodoviPoraz() { return bodoviPoraz; }
    public List<Ekipa> getEkipe() { return ekipe; }
    public List<Utakmica> getUtakmice() { return utakmice; }
    public List<KupKolo> getKupKola() { return kupKola; }
    public List<Strijelac> getStrijelci() { return strijelci; }

    @Override
    public String toString() { return naziv + " (" + sport + (kup ? ", kup" : ", liga") + ")"; }
}
