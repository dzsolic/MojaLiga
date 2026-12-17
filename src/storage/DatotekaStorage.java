package storage;

import model.Podaci;
import java.io.*;

public class DatotekaStorage {
    private static final String FAJL = "mojaliga.dat";

    public void sacuvaj(Podaci podaci) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FAJL))) {
            out.writeObject(podaci);
        }
    }

    // ako datoteka ne postoji ili je oštećena, vraća prazne podatke
    public Podaci ucitaj() {
        File f = new File(FAJL);
        if (!f.exists()) return new Podaci();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (Podaci) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new Podaci();
        }
    }
}