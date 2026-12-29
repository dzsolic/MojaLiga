package service;

import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KupTest {
    private final Kup kup = new Kup();

    private Turnir turnir(int brojEkipa, boolean uzvratne) {
        Turnir t = new Turnir("Test", "Fudbal", true, uzvratne);
        for (int i = 1; i <= brojEkipa; i++) t.dodajEkipu(new Ekipa("E" + i));
        kup.pocni(t);
        return t;
    }

    @Test
    void neparanBrojEkipaDajeSlobodnuEkipu() {
        KupKolo kolo = kup.posljednjeKolo(turnir(5, false));
        assertEquals(2, kolo.getParovi().size());
        assertNotNull(kolo.getSlobodna());
    }

    @Test
    void sljedeceKoloNeMozeBezRezultata() {
        Turnir t = turnir(4, false);
        assertFalse(kup.sljedeceKolo(t));
        assertEquals(1, t.getKupKola().size());
    }

    @Test
    void pobjedniciProlazeDoKraja() {
        Turnir t = turnir(4, false);
        for (KupPar p : kup.posljednjeKolo(t).getParovi()) p.getPrva().unesiRezultat(2, 0);
        assertTrue(kup.sljedeceKolo(t));
        assertNull(kup.pobjednikTurnira(t));

        KupPar finale = kup.posljednjeKolo(t).getParovi().get(0);
        finale.getPrva().unesiRezultat(0, 1);
        assertSame(finale.getEkipa2(), kup.pobjednikTurnira(t));
    }

    @Test
    void nerijesenoUkupnoTraziPobjednikaPenala() {
        Turnir t = turnir(2, true);
        KupPar p = kup.posljednjeKolo(t).getParovi().get(0);
        p.getPrva().unesiRezultat(1, 0);
        p.getUzvrat().unesiRezultat(1, 0);
        assertNull(kup.pobjednikTurnira(t));

        p.setPobjednikPenala(p.getEkipa2());
        assertSame(p.getEkipa2(), kup.pobjednikTurnira(t));
    }
}
