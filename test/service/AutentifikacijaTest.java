package service;

import model.Korisnik;
import org.junit.jupiter.api.Test;
import service.Validacija.Greska;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AutentifikacijaTest {
    private final List<Korisnik> korisnici = new ArrayList<>();
    private final Autentifikacija auth = new Autentifikacija(korisnici);

    private Greska registruj(String user, String lozinka, String ime, String prezime, String email) {
        return auth.registruj(user, lozinka, ime, prezime, email, false);
    }

    @Test
    void ispravnaRegistracijaIPrijava() {
        assertNull(registruj("amar.h", "tajna123", "Amar", "Hadžić", "amar@primjer.ba"));
        assertNotNull(auth.prijavi("AMAR.H", "tajna123"));
        assertNull(auth.prijavi("amar.h", "pogresna"));
        assertNotEquals("tajna123", korisnici.get(0).getHashLozinke());
    }

    @Test
    void odbijaNeispravanUnos() {
        assertEquals(Greska.KORISNICKO_IME_PRAZNO, registruj("", "tajna123", "A", "B", "a@b.ba"));
        assertEquals(Greska.KORISNICKO_IME_NEISPRAVNO, registruj("dva imena", "tajna123", "A", "B", "a@b.ba"));
        assertEquals(Greska.LOZINKA_KRATKA, registruj("amar", "123", "A", "B", "a@b.ba"));
        assertEquals(Greska.IME_PRAZNO, registruj("amar", "tajna123", "", "B", "a@b.ba"));
        assertEquals(Greska.IME_NEISPRAVNO, registruj("amar", "tajna123", "123", "B", "a@b.ba"));
        assertEquals(Greska.PREZIME_PRAZNO, registruj("amar", "tajna123", "A", " ", "a@b.ba"));
        assertEquals(Greska.EMAIL_PRAZAN, registruj("amar", "tajna123", "A", "B", ""));
        for (String email : new String[]{"ab.ba", "a@b", "a@@b.ba", "a b@c.ba", "a@.ba"}) {
            assertEquals(Greska.EMAIL_NEISPRAVAN, registruj("amar", "tajna123", "A", "B", email), email);
        }
        assertTrue(korisnici.isEmpty());
    }

    @Test
    void odbijaZauzetoKorisnickoIme() {
        assertNull(registruj("amar", "tajna123", "Amar", "Hadžić", "amar@primjer.ba"));
        assertEquals(Greska.KORISNICKO_IME_ZAUZETO,
                registruj("Amar", "tajna123", "Amar", "Hadžić", "amar@primjer.ba"));
    }

    @Test
    void promjenaLozinke() {
        registruj("amar", "tajna123", "Amar", "Hadžić", "amar@primjer.ba");
        Korisnik k = korisnici.get(0);
        assertFalse(auth.promijeniLozinku(k, "pogresna", "novaLozinka"));
        assertFalse(auth.promijeniLozinku(k, "tajna123", "123"));
        assertTrue(auth.promijeniLozinku(k, "tajna123", "novaLozinka"));
        assertNotNull(auth.prijavi("amar", "novaLozinka"));
    }
}
