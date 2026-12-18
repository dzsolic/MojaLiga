MojaLiga
MojaLiga je desktop aplikacija napisana u Javi (Java Swing) namijenjena organizaciji i praćenju rekreativnih sportskih liga i kup turnira. Omogućava jednostavno kreiranje turnira, nasumično izvlačenje parova, automatski raspored utakmica, praćenje tabele, liste strijelaca i historije turnira.

Funkcionalnosti
Korisnički nalozi i uloge:
Registracija i prijava korisnika.
Dva tipa korisnika: Organizator (kreiranje i uređivanje turnira, unos rezultata, poslovni profil) i Korisnik/Igrač (pregled turnira, tabela, rasporeda i strijelaca).
Kreiranje i upravljanje turnirima:
Podrška za više sportova (Mali fudbal, Fudbal, Košarka, Stoni tenis, E-sport / FIFA).
Dva formata takmičenja: Liga (svako sa svakim, opciono sa uzvratnim utakmicama) i Kup (eliminacijski sistem sa izvlačenjem narednih kola i penalima/produžecima).
Prilagodljiv sistem bodovanja (bodovi za pobjedu, neriješeno i poraz).
Nasumično izvlačenje parova i automatsko generisanje rasporeda.
Praćenje takmičenja:
Automatsko računanje tabele (OU, P, N, I, GD, GP, GR, bodovi) i rangiranje.
Unos i evidencija rezultata po kolima.
Lista strijelaca sa mogućnošću dodavanja i uklanjanja golova.
Dashboard i profili:
Pregled aktivnih i ukupnih turnira, broja ekipa, narednih utakmica i zadnjih rezultata.
Upravljanje ličnim profilom i promjena lozinke.
Poslovni profil za organizatore (podaci o klubu/sali, usluge, billing i historija turnira).
Prilagođavanje (Postavke):
Podrška za svijetlu i tamnu temu.
Dvojezični interfejs (Bosanski / Engleski).
Podešavanje veličine teksta (pristupačnost).
Lokalno čuvanje podataka:
Svi podaci o korisnicima, turnirima i rezultatima čuvaju se lokalno na disku putem DatotekaStorage klase.

Struktura projekta
Projekat je organizovan u jasne pakete prema odgovornostima:
src/
├── Main.java                 # Ulazna tačka aplikacije
├── model/                    # Klase modela podataka
│   ├── Ekipa.java
│   ├── Korisnik.java
│   ├── KupKolo.java
│   ├── KupPar.java
│   ├── Podaci.java
│   ├── RedTabele.java
│   ├── Strijelac.java
│   ├── Turnir.java
│   └── Utakmica.java
├── service/                  # Poslovna logika aplikacije
│   ├── Autentifikacija.java
│   ├── Izvlacenje.java
│   ├── Kup.java
│   ├── RasporedLige.java
│   ├── Strijelci.java
│   └── Tabela.java
├── storage/                  # Učitavanje i čuvanje podataka
│   └── DatotekaStorage.java
└── ui/                       # Korisnički interfejs (Java Swing)
    ├── Aplikacija.java
    ├── DashboardPanel.java
    ├── GlavniProzor.java
    ├── LoginEkran.java
    ├── NoviTurnirPanel.java
    ├── OAplikaciji.java
    ├── PoslovniPanel.java
    ├── PostavkePanel.java
    ├── ProfilPanel.java
    ├── RegistracijaEkran.java
    ├── SplashEkran.java
    ├── TurnirPanel.java
    ├── UIStil.java           # Moderna paleta boja, zaobljena dugmad, kartice i tabele
    └── WelcomeEkran.java

Tehnologije
Jezik: Java (JDK 8 ili noviji)
GUI: Java Swing (bez eksternih biblioteka)
Skladištenje podataka: Lokalna datoteka (storage/DatotekaStorage.java)

Pokretanje aplikacije
Preko IDE-a (IntelliJ IDEA / Eclipse / NetBeans)
Kloniraj ili otpakuj projekat na računar.
Otvori projekat u svom Java IDE-u.
Pokreni src/Main.java.
Preko komandne linije (Terminal / CMD)
Pozicioniraj se u root folder projekta i izvrši:
javac -d out src/Main.java src/model/*.java src/service/*.java src/storage/*.java src/ui/*.java
java -cp out Main

Autori
Džejlan Solić
Ajdin Fazlihodžić

