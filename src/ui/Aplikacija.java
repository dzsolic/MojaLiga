package ui;

import model.*;
import service.Autentifikacija;
import service.Kup;
import service.Tabela;
import storage.DatotekaStorage;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.io.IOException;
import java.util.Collections;

public class Aplikacija {
    public static Podaci podaci;
    public static Autentifikacija auth;
    private static final DatotekaStorage storage = new DatotekaStorage();

    public static void pokreni() {
        podaci = storage.ucitaj();
        auth = new Autentifikacija(podaci.getKorisnici());
        primijeniTemu();
        upozoriNaOstecenePodatke();
        new SplashEkran().setVisible(true);
    }

    // Ako datoteka nije mogla biti učitana, korisnik to mora znati prije nego nastavi
    private static void upozoriNaOstecenePodatke() {
        if (!storage.isOstecena()) return;
        String tekst = "Datoteka s podacima je oštećena i nije učitana.\n";
        if (storage.getKopija() != null) {
            tekst += "Njena kopija je sačuvana kao:\n" + storage.getKopija().getAbsolutePath()
                    + "\nAplikacija se pokreće s praznim podacima.";
        } else {
            tekst += "Kopiju nije bilo moguće napraviti, pa se izmjene neće čuvati\n"
                    + "kako originalna datoteka ne bi bila prepisana.";
        }
        JOptionPane.showMessageDialog(null, tekst, "MojaLiga", JOptionPane.WARNING_MESSAGE);
    }

    public static Korisnik korisnik() { return auth.getPrijavljeni(); }

    public static boolean organizator() {
        Korisnik k = korisnik();
        return k != null && k.isOrganizator();
    }

    public static void sacuvaj() {
        try {
            storage.sacuvaj(podaci);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Greška pri čuvanju podataka: " + e.getMessage());
        }
    }

    public static String t(String bs, String en) {
        return "en".equals(podaci.getJezik()) ? en : bs;
    }

    public static Ekipa pobjednik(Turnir t) {
        return t.isKup() ? new Kup().pobjednikTurnira(t) : new Tabela().pobjednikLige(t);
    }

    public static void poruka(String tekst) {
        JOptionPane.showMessageDialog(null, tekst);
    }

    public static void primijeniTemu() {
        boolean tamna = podaci.isTamna();
        Color bg = tamna ? new Color(40, 44, 48) : new Color(238, 242, 240);
        Color fg = tamna ? new Color(230, 230, 230) : Color.BLACK;
        Color polje = tamna ? new Color(62, 66, 70) : Color.WHITE;

        String[] pozadina = {"Panel", "OptionPane", "CheckBox", "Slider", "ScrollPane", "Viewport"};
        for (String k : pozadina) UIManager.put(k + ".background", bg);
        UIManager.put("TabbedPane.contentAreaColor", bg);

        String[] polja = {"TextField", "PasswordField", "TextArea", "List", "Table",
                "ComboBox", "Spinner", "FormattedTextField"};
        for (String k : polja) {
            UIManager.put(k + ".background", polje);
            UIManager.put(k + ".foreground", fg);
        }
        UIManager.put("TextField.caretForeground", fg);
        UIManager.put("PasswordField.caretForeground", fg);
        UIManager.put("TextArea.caretForeground", fg);

        String[] tekst = {"Label", "CheckBox", "Slider", "OptionPane", "TitledBorder"};
        for (String k : tekst) UIManager.put(k + ".foreground", fg);
        UIManager.put("OptionPane.messageForeground", fg);
        UIManager.put("TitledBorder.titleColor", fg);

        int velicina = podaci.getVelicinaTeksta();
        for (Object key : Collections.list(UIManager.getDefaults().keys())) {
            Object v = UIManager.get(key);
            if (v instanceof FontUIResource) {
                Font f = (Font) v;
                UIManager.put(key, new FontUIResource(f.deriveFont((float) velicina)));
            }
        }
    }
}
