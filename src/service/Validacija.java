package service;

import java.util.regex.Pattern;

/** Pravila za korisnički unos. Svaka provjera vraća prvu pronađenu grešku ili null. */
public class Validacija {

    public enum Greska {
        KORISNICKO_IME_PRAZNO,
        KORISNICKO_IME_NEISPRAVNO,
        KORISNICKO_IME_ZAUZETO,
        LOZINKA_KRATKA,
        IME_PRAZNO,
        IME_NEISPRAVNO,
        PREZIME_PRAZNO,
        PREZIME_NEISPRAVNO,
        EMAIL_PRAZAN,
        EMAIL_NEISPRAVAN
    }

    // 3-20 znakova: slova, cifre, tačka, donja crta i crtica (bez razmaka)
    private static final Pattern KORISNICKO_IME = Pattern.compile("[\\p{L}\\p{N}._-]{3,20}");
    // slova, a između njih razmak, crtica ili apostrof
    private static final Pattern IME = Pattern.compile("\\p{L}+([ '’-]\\p{L}+)*");
    // nesto@domena.nastavak
    private static final Pattern EMAIL = Pattern.compile(
            "[A-Za-z0-9._%+-]+@([A-Za-z0-9]([A-Za-z0-9-]*[A-Za-z0-9])?\\.)+[A-Za-z]{2,}");

    public static Greska korisnickoIme(String s) {
        if (prazno(s)) return Greska.KORISNICKO_IME_PRAZNO;
        return KORISNICKO_IME.matcher(s).matches() ? null : Greska.KORISNICKO_IME_NEISPRAVNO;
    }

    public static Greska lozinka(String s) {
        return s == null || s.length() < 6 ? Greska.LOZINKA_KRATKA : null;
    }

    // ime, prezime i e-mail: koristi se i pri registraciji i na profilu
    public static Greska licniPodaci(String ime, String prezime, String email) {
        if (prazno(ime)) return Greska.IME_PRAZNO;
        if (!IME.matcher(ime).matches()) return Greska.IME_NEISPRAVNO;
        if (prazno(prezime)) return Greska.PREZIME_PRAZNO;
        if (!IME.matcher(prezime).matches()) return Greska.PREZIME_NEISPRAVNO;
        if (prazno(email)) return Greska.EMAIL_PRAZAN;
        return EMAIL.matcher(email).matches() ? null : Greska.EMAIL_NEISPRAVAN;
    }

    private static boolean prazno(String s) {
        return s == null || s.isBlank();
    }
}
