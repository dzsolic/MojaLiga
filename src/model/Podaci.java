package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Podaci implements Serializable {
    private List<Korisnik> korisnici = new ArrayList<>();
    private List<Turnir> turniri = new ArrayList<>();
    private String jezik = "bs";
    private boolean tamna = false;
    private int velicinaTeksta = 14;

    public List<Korisnik> getKorisnici() { return korisnici; }
    public List<Turnir> getTurniri() { return turniri; }
    public String getJezik() { return jezik; }
    public void setJezik(String jezik) { this.jezik = jezik; }
    public boolean isTamna() { return tamna; }
    public void setTamna(boolean tamna) { this.tamna = tamna; }
    public int getVelicinaTeksta() { return velicinaTeksta; }
    public void setVelicinaTeksta(int v) { this.velicinaTeksta = v; }
}
