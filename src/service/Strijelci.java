package service;

import model.*;
import java.util.*;

public class Strijelci {

    public void dodajGol(Turnir t, String ime, Ekipa ekipa) {
        for (Strijelac s : t.getStrijelci()) {
            if (s.getIme().equalsIgnoreCase(ime) && s.getEkipa() == ekipa) {
                s.dodajGol();
                return;
            }
        }
        Strijelac novi = new Strijelac(ime, ekipa);
        novi.dodajGol();
        t.getStrijelci().add(novi);
    }

    public void ukloniGol(Turnir t, Strijelac s) {
        s.ukloniGol();
        if (s.getGolovi() == 0) {
            t.getStrijelci().remove(s);
        }
    }

    public List<Strijelac> rangLista(Turnir t) {
        List<Strijelac> lista = new ArrayList<>(t.getStrijelci());
        lista.sort(Comparator.comparingInt(Strijelac::getGolovi).reversed());
        return lista;
    }
}
