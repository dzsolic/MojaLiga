# MojaLiga

Desktop aplikacija za organizaciju rekreativnih liga i kup turnira, izrađena u čistom **Java Swing**-u bez eksternih biblioteka.

## Ključne funkcionalnosti

* **Liga i Kup sistemi** – automatsko generisanje rasporeda utakmica i nasumično izvlačenje parova (sa ili bez uzvratnih utakmica)
* **Praćenje rezultata** – automatsko računanje tabele (bodovi, gol-razlika), prolaza u sljedeće kolo i penala/produžetaka
* **Lista strijelaca** – evidencija i rang-lista strijelaca po turniru
* **Korisničke uloge** – razdvojen pristup za organizatore (kreiranje i uređivanje turnira) i obične korisnike
* **Poslovni profil** – evidencija kluba, usluga, naplate/kotizacija i historija turnira
* **Prilagođavanje izgleda** – podrška za svijetlu i tamnu temu, bosanski i engleski jezik te podešavanje veličine teksta
* **Lokalna pohrana** – automatsko čuvanje i učitavanje podataka u fajl


## Struktura projekta

* `src/Main.java` – Ulazna tačka aplikacije
* `src/model/` – Klase modela (`Turnir`, `Ekipa`, `Utakmica`, `Korisnik`, `KupKolo`...)
* `src/service/` – Poslovna logika (`Tabela`, `Kup`, `RasporedLige`, `Strijelci`, `Autentifikacija`...)
* `src/storage/` – Čuvanje i učitavanje podataka (`DatotekaStorage`)
* `src/ui/` – Korisnički interfejs (Java Swing ekrani i paneli)


Jezik: Java (JDK 8 ili noviji)

GUI: Java Swing (bez eksternih biblioteka)

Skladištenje podataka: Lokalna datoteka (storage/DatotekaStorage.java)


Autori:

Džejlan Solić

Ajdin Fazlihodžić

