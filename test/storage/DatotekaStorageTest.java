package storage;

import model.Podaci;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

class DatotekaStorageTest {
    @TempDir
    File folder;

    @Test
    void sacuvaniPodaciSeUcitavaju() throws IOException {
        DatotekaStorage s = new DatotekaStorage(new File(folder, "test.dat"));
        Podaci p = new Podaci();
        p.setJezik("en");
        s.sacuvaj(p);
        s.sacuvaj(p);
        assertEquals("en", s.ucitaj().getJezik());
        assertFalse(s.isOstecena());
    }

    @Test
    void ostecenaDatotekaDobijaKopiju() throws IOException {
        File fajl = new File(folder, "test.dat");
        byte[] smece = "pokvareno".getBytes();
        Files.write(fajl.toPath(), smece);
        DatotekaStorage s = new DatotekaStorage(fajl);

        assertTrue(s.ucitaj().getKorisnici().isEmpty());
        assertTrue(s.isOstecena());
        s.sacuvaj(new Podaci());
        assertArrayEquals(smece, Files.readAllBytes(s.getKopija().toPath()));
    }
}
