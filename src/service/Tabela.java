package service;

import model.*;
import java.util.*;

public class Tabela {

    public List<RedTabele> izracunaj(Turnir t) {
        Map<Ekipa, RedTabele> redovi = new LinkedHashMap<>();
        for (Ekipa e : t.getEkipe()) {
            redovi.put(e, new RedTabele(e));
        }

        for (Utakmica u : t.getUtakmice()) {
            if (!u.isOdigrana()) continue;
            redovi.get(u.getDomaci()).dodajRezultat(u.getGolDomaci(), u.getGolGost(), t);
            redovi.get(u.getGost()).dodajRezultat(u.getGolGost(), u.getGolDomaci(), t);
        }

        List<RedTabele> tabela = new ArrayList<>(redovi.values());
        tabela.sort(
            Comparator.comparingInt(RedTabele::getBodovi).reversed()
                .thenComparing(Comparator.comparingInt(RedTabele::getGolRazlika).reversed())
                .thenComparing(Comparator.comparingInt(RedTabele::getGolDati).reversed())
        );
        return tabela;
    }

    // Pobjednik lige (null dok sve utakmice nisu odigrane)
    public Ekipa pobjednikLige(Turnir t) {
        if (t.getUtakmice().isEmpty()) return null;
        for (Utakmica u : t.getUtakmice()) {
            if (!u.isOdigrana()) return null;
        }
        return izracunaj(t).get(0).getEkipa();
    }
}
