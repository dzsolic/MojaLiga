package ui;

import model.Korisnik;
import service.Validacija;
import service.Validacija.Greska;

import javax.swing.*;
import java.awt.*;

public class ProfilPanel extends JPanel {

    public ProfilPanel() {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        Korisnik k = Aplikacija.korisnik();

        JLabel naslov = new JLabel(Aplikacija.t("Moj profil", "My profile"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());
        add(naslov, BorderLayout.NORTH);

        JTextField ime = UIStil.stilizujPolje(new JTextField(k.getIme()));
        JTextField prezime = UIStil.stilizujPolje(new JTextField(k.getPrezime()));
        JTextField email = UIStil.stilizujPolje(new JTextField(k.getEmail()));
        JComboBox<String> sport = new JComboBox<>(new String[]{"-", "Mali fudbal", "Fudbal", "Košarka",
                "Stoni tenis", "E-sport (FIFA)"});
        sport.setSelectedItem(k.getOmiljeniSport().isEmpty() ? "-" : k.getOmiljeniSport());
        UIStil.Dugme sacuvaj = UIStil.primarno(Aplikacija.t("Sačuvaj izmjene", "Save changes"));

        UIStil.Kartica forma = new UIStil.Kartica(18);
        forma.setLayout(new GridLayout(0, 2, 12, 12));
        forma.add(new JLabel(Aplikacija.t("Korisničko ime", "Username")));
        forma.add(new JLabel(k.getKorisnickoIme() + (k.isOrganizator() ? "  (organizator)" : "")));
        forma.add(new JLabel(Aplikacija.t("Ime", "First name")));
        forma.add(ime);
        forma.add(new JLabel(Aplikacija.t("Prezime", "Last name")));
        forma.add(prezime);
        forma.add(new JLabel("E-mail"));
        forma.add(email);
        forma.add(new JLabel(Aplikacija.t("Omiljeni sport", "Favourite sport")));
        forma.add(sport);
        forma.add(new JLabel(""));
        forma.add(sacuvaj);

        sacuvaj.addActionListener(e -> {
            Greska greska = Validacija.licniPodaci(ime.getText().trim(),
                    prezime.getText().trim(), email.getText().trim());
            if (greska != null) {
                Aplikacija.poruka(PorukeValidacije.tekst(greska));
                return;
            }
            k.setIme(ime.getText().trim());
            k.setPrezime(prezime.getText().trim());
            k.setEmail(email.getText().trim());
            k.setOmiljeniSport("-".equals(sport.getSelectedItem()) ? "" : (String) sport.getSelectedItem());
            Aplikacija.sacuvaj();
            Aplikacija.poruka(Aplikacija.t("Podaci su sačuvani.", "Changes saved."));
        });

        JPasswordField stara = new JPasswordField();
        UIStil.stilizujPolje(stara);
        JPasswordField nova = new JPasswordField();
        UIStil.stilizujPolje(nova);
        UIStil.Dugme promijeni = UIStil.sekundarno(Aplikacija.t("Promijeni lozinku", "Change password"));

        UIStil.Kartica lozinka = new UIStil.Kartica(18);
        lozinka.setLayout(new GridLayout(0, 2, 12, 12));
        JLabel lozNaslov = new JLabel(Aplikacija.t("Promjena lozinke", "Change password"));
        lozNaslov.setFont(lozNaslov.getFont().deriveFont(Font.BOLD, 16f));
        lozNaslov.setForeground(UIStil.tekst());
        lozinka.add(lozNaslov);
        lozinka.add(new JLabel(""));
        lozinka.add(new JLabel(Aplikacija.t("Stara lozinka", "Old password")));
        lozinka.add(stara);
        lozinka.add(new JLabel(Aplikacija.t("Nova lozinka (min. 6 znakova)", "New password (min. 6 characters)")));
        lozinka.add(nova);
        lozinka.add(new JLabel(""));
        lozinka.add(promijeni);

        promijeni.addActionListener(e -> {
            boolean ok = Aplikacija.auth.promijeniLozinku(k, new String(stara.getPassword()),
                    new String(nova.getPassword()));
            if (ok) {
                Aplikacija.sacuvaj();
                stara.setText("");
                nova.setText("");
                Aplikacija.poruka(Aplikacija.t("Lozinka je promijenjena.", "Password changed."));
            } else {
                Aplikacija.poruka(Aplikacija.t("Stara lozinka nije tačna ili je nova prekratka.",
                        "The old password is wrong or the new one is too short."));
            }
        });

        JPanel sredina = new JPanel(new GridLayout(2, 1, 16, 16));
        sredina.setOpaque(false);
        sredina.add(forma);
        sredina.add(lozinka);

        JPanel omot = new JPanel(new BorderLayout());
        omot.setOpaque(false);
        omot.add(sredina, BorderLayout.NORTH);
        add(omot, BorderLayout.CENTER);
    }
}