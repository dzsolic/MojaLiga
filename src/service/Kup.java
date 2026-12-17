package service;

import model.*;
import java.util.*;

public class Kup {
    private Izvlacenje izvlacenje = new Izvlacenje();

    // Počinje kup: izvlači prvo kolo među svim ekipama
    public void pocni(Turnir t) {
        t.getKupKola().clear();
        napraviKolo(t, t.getEkipe());
    }

    private void napraviKolo(Turnir t, List<Ekipa> ekipe) {
        int broj = t.getKupKola().size() + 1;
        List<Utakmica> prve = izvlacenje.izvuciKolo(ekipe, broj);
        KupKolo kolo = new KupKolo(broj, izvlacenje.getSlobodna());
        for (Utakmica u : prve) {
            Utakmica uzvrat = t.isUzvratne() ? new Utakmica(u.getGost(), u.getDomaci(), broj) : null;
            kolo.dodaj(new KupPar(u, uzvrat));
        }
        t.getKupKola().add(kolo);
    }

    public KupKolo posljednjeKolo(Turnir t) {
        List<KupKolo> k = t.getKupKola();
        return k.isEmpty() ? null : k.get(k.size() - 1);
    }

    // Ako je zadnje kolo završeno, izvlači sljedeće. Vraća false ako nema sljedećeg kola.
    public boolean sljedeceKolo(Turnir t) {
        KupKolo zadnje = posljednjeKolo(t);
        if (zadnje == null || !zadnje.zavrseno()) return false;

        List<Ekipa> prolaze = new ArrayList<>();
        for (KupPar p : zadnje.getParovi()) {
            prolaze.add(p.getPobjednik());
        }
        if (zadnje.getSlobodna() != null) {
            prolaze.add(zadnje.getSlobodna());
        }
        if (prolaze.size() < 2) return false;

        napraviKolo(t, prolaze);
        return true;
    }

    // Pobjednik turnira (null dok finale nije završeno)
    public Ekipa pobjednikTurnira(Turnir t) {
        KupKolo zadnje = posljednjeKolo(t);
        if (zadnje == null) return null;
        if (zadnje.getParovi().size() == 1 && zadnje.getSlobodna() == null) {
            return zadnje.getParovi().get(0).getPobjednik();
        }
        return null;
    }
}