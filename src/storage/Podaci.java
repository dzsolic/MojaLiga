package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Podaci implements Serializable {
    private List<Korisnik> korisnici = new ArrayList<>();
    private List<Turnir> turniri = new ArrayList<>();

    public List<Korisnik> getKorisnici() { return korisnici; }
    public List<Turnir> getTurniri() { return turniri; }
}