package service;

import model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TabelaTest {
    private final Tabela tabela = new Tabela();
    private final Ekipa a = new Ekipa("A"), b = new Ekipa("B"), c = new Ekipa("C");

    private Turnir turnir() {
        Turnir t = new Turnir("Test", "Fudbal", false, false);
        t.dodajEkipu(a);
        t.dodajEkipu(b);
        t.dodajEkipu(c);
        return t;
    }

    private void utakmica(Turnir t, Ekipa d, Ekipa g, int golD, int golG) {
        Utakmica u = new Utakmica(d, g, 1);
        u.unesiRezultat(golD, golG);
        t.dodajUtakmicu(u);
    }

    @Test
    void racunaBodoveIGolove() {
        Turnir t = turnir();
        utakmica(t, a, b, 3, 1);
        utakmica(t, a, c, 2, 2);

        RedTabele prvi = tabela.izracunaj(t).get(0);
        assertSame(a, prvi.getEkipa());
        assertEquals(2, prvi.getOdigrano());
        assertEquals(4, prvi.getBodovi());
        assertEquals(2, prvi.getGolRazlika());
    }

    @Test
    void jednakiBodoviOdlucujeGolRazlika() {
        Turnir t = turnir();
        utakmica(t, a, c, 1, 0);
        utakmica(t, b, c, 4, 0);

        List<RedTabele> redovi = tabela.izracunaj(t);
        assertSame(b, redovi.get(0).getEkipa());
        assertSame(a, redovi.get(1).getEkipa());
    }

    @Test
    void pobjednikTekKadSuSveUtakmiceOdigrane() {
        Turnir t = turnir();
        utakmica(t, a, b, 1, 0);
        Utakmica zadnja = new Utakmica(b, c, 2);
        t.dodajUtakmicu(zadnja);
        assertNull(tabela.pobjednikLige(t));

        zadnja.unesiRezultat(0, 0);
        assertSame(a, tabela.pobjednikLige(t));
    }
}
