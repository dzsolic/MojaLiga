package service;

import model.Korisnik;
import service.Validacija.Greska;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.UUID;

public class Autentifikacija {
    private List<Korisnik> korisnici;
    private Korisnik prijavljeni;

    public Autentifikacija(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    private static String hash(String lozinka, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] b = md.digest((salt + lozinka).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte x : b) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private Korisnik nadji(String korisnickoIme) {
        for (Korisnik k : korisnici) {
            if (k.getKorisnickoIme().equalsIgnoreCase(korisnickoIme)) return k;
        }
        return null;
    }

    /** Registruje korisnika. Vraća null ako je uspjelo, inače razlog odbijanja. */
    public Greska registruj(String korisnickoIme, String lozinka, String ime,
                            String prezime, String email, boolean organizator) {
        Greska greska = Validacija.korisnickoIme(korisnickoIme);
        if (greska == null && nadji(korisnickoIme) != null) greska = Greska.KORISNICKO_IME_ZAUZETO;
        if (greska == null) greska = Validacija.lozinka(lozinka);
        if (greska == null) greska = Validacija.licniPodaci(ime, prezime, email);
        if (greska != null) return greska;

        String salt = UUID.randomUUID().toString();
        korisnici.add(new Korisnik(korisnickoIme, salt, hash(lozinka, salt),
                ime, prezime, email, organizator));
        return null;
    }

    public Korisnik prijavi(String korisnickoIme, String lozinka) {
        Korisnik k = nadji(korisnickoIme);
        if (k == null) return null;
        if (!k.getHashLozinke().equals(hash(lozinka, k.getSalt()))) return null;
        prijavljeni = k;
        return k;
    }

    public boolean promijeniLozinku(Korisnik k, String stara, String nova) {
        if (!k.getHashLozinke().equals(hash(stara, k.getSalt())) || Validacija.lozinka(nova) != null) return false;
        String salt = UUID.randomUUID().toString();
        k.setLozinka(salt, hash(nova, salt));
        return true;
    }

    public void odjavi() { prijavljeni = null; }
    public Korisnik getPrijavljeni() { return prijavljeni; }
}
