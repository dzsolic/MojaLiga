package ui;

import service.Validacija.Greska;

/** Tekst poruke za svaku grešku validacije, na izabranom jeziku. */
public class PorukeValidacije {

    public static String tekst(Greska g) {
        switch (g) {
            case KORISNICKO_IME_PRAZNO:
                return Aplikacija.t("Upiši korisničko ime.", "Enter a username.");
            case KORISNICKO_IME_NEISPRAVNO:
                return Aplikacija.t("Korisničko ime mora imati 3-20 znakova: slova, cifre, . _ - (bez razmaka).",
                        "The username must have 3-20 characters: letters, digits, . _ - (no spaces).");
            case KORISNICKO_IME_ZAUZETO:
                return Aplikacija.t("To korisničko ime je zauzeto.", "That username is taken.");
            case LOZINKA_KRATKA:
                return Aplikacija.t("Lozinka mora imati najmanje 6 znakova.",
                        "The password must have at least 6 characters.");
            case IME_PRAZNO:
                return Aplikacija.t("Upiši ime.", "Enter your first name.");
            case IME_NEISPRAVNO:
                return Aplikacija.t("Ime smije sadržavati samo slova, razmak, crticu i apostrof.",
                        "The first name may only contain letters, spaces, hyphens and apostrophes.");
            case PREZIME_PRAZNO:
                return Aplikacija.t("Upiši prezime.", "Enter your last name.");
            case PREZIME_NEISPRAVNO:
                return Aplikacija.t("Prezime smije sadržavati samo slova, razmak, crticu i apostrof.",
                        "The last name may only contain letters, spaces, hyphens and apostrophes.");
            case EMAIL_PRAZAN:
                return Aplikacija.t("Upiši e-mail adresu.", "Enter your e-mail address.");
            case EMAIL_NEISPRAVAN:
                return Aplikacija.t("E-mail adresa nije ispravna (primjer: ime@domena.ba).",
                        "The e-mail address is not valid (example: name@domain.com).");
            default:
                throw new IllegalArgumentException("Nepoznata greška: " + g);
        }
    }
}
