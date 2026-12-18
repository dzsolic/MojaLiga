package model;

import java.io.Serializable;

public class Korisnik implements Serializable {
    private String korisnickoIme;
    private String salt;
    private String hashLozinke;
    private String ime;
    private String prezime;
    private String email;
    private boolean organizator;
    private String omiljeniSport = "";
    // poslovni profil
    private String nazivKluba = "";
    private String usluge = "";
    private String billing = "";

    public Korisnik(String korisnickoIme, String salt, String hashLozinke,
                    String ime, String prezime, String email, boolean organizator) {
        this.korisnickoIme = korisnickoIme;
        this.salt = salt;
        this.hashLozinke = hashLozinke;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.organizator = organizator;
    }

    public String getKorisnickoIme() { return korisnickoIme; }
    public String getSalt() { return salt; }
    public String getHashLozinke() { return hashLozinke; }
    public void setLozinka(String salt, String hash) { this.salt = salt; this.hashLozinke = hash; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isOrganizator() { return organizator; }
    public String getOmiljeniSport() { return omiljeniSport; }
    public void setOmiljeniSport(String s) { this.omiljeniSport = s; }
    public String getNazivKluba() { return nazivKluba; }
    public void setNazivKluba(String s) { this.nazivKluba = s; }
    public String getUsluge() { return usluge; }
    public void setUsluge(String s) { this.usluge = s; }
    public String getBilling() { return billing; }
    public void setBilling(String s) { this.billing = s; }
}
