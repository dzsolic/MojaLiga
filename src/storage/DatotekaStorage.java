package storage;

import model.Podaci;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/** Čuvanje i učitavanje svih podataka aplikacije iz jedne datoteke. */
public class DatotekaStorage {
    private final File fajl;
    private boolean ostecena;
    private File kopija;

    public DatotekaStorage() {
        this(new File("mojaliga.dat"));
    }

    public DatotekaStorage(File fajl) {
        this.fajl = fajl;
    }

    public void sacuvaj(Podaci podaci) throws IOException {
        // bez rezervne kopije oštećenu datoteku ne smijemo prepisati
        if (ostecena && kopija == null) {
            throw new IOException("Oštećena datoteka " + fajl.getName() + " nema rezervnu kopiju.");
        }
        // prvo u privremenu datoteku, da prekid pri pisanju ne pokvari postojeće podatke
        File privremeni = new File(fajl.getPath() + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(privremeni))) {
            out.writeObject(podaci);
        }
        Files.move(privremeni.toPath(), fajl.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    public Podaci ucitaj() {
        ostecena = false;
        kopija = null;
        if (!fajl.exists()) return new Podaci();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fajl))) {
            return (Podaci) in.readObject();
        } catch (IOException | ClassNotFoundException | RuntimeException e) {
            ostecena = true;
            napraviKopiju();
            return new Podaci();
        }
    }

    // mojaliga.dat.bak, a ako već postoji onda .bak1, .bak2... (stara kopija se ne briše)
    private void napraviKopiju() {
        File cilj = new File(fajl.getPath() + ".bak");
        for (int i = 1; cilj.exists(); i++) {
            cilj = new File(fajl.getPath() + ".bak" + i);
        }
        try {
            Files.copy(fajl.toPath(), cilj.toPath());
            kopija = cilj;
        } catch (IOException e) {
            kopija = null;
        }
    }

    public boolean isOstecena() { return ostecena; }
    public File getKopija() { return kopija; }
}
