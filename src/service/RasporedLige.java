package service;

import model.*;
import java.util.*;

public class RasporedLige {

    // Liga: svako sa svakim, uz uzvrat ako je uključen
    public void napraviLigu(Turnir t) {
        List<Ekipa> lista = new ArrayList<>(t.getEkipe());
        if (lista.size() % 2 != 0) {
            lista.add(null);                  // null = slobodna ekipa u tom kolu
        }
        int n = lista.size();
        int brojKola = n - 1;
        List<Utakmica> prvi = new ArrayList<>();

        for (int kolo = 0; kolo < brojKola; kolo++) {
            for (int i = 0; i < n / 2; i++) {
                Ekipa a = lista.get(i);
                Ekipa b = lista.get(n - 1 - i);
                if (a != null && b != null) {
                    prvi.add(new Utakmica(a, b, kolo + 1));
                }
            }
            lista.add(1, lista.remove(n - 1));
        }

        for (Utakmica u : prvi) {
            t.dodajUtakmicu(u);
        }
        if (t.isUzvratne()) {
            for (Utakmica u : prvi) {
                t.dodajUtakmicu(new Utakmica(u.getGost(), u.getDomaci(), u.getKolo() + brojKola));
            }
        }
    }
}
