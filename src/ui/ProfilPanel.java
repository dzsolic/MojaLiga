package ui;

import model.Korisnik;

import javax.swing.*;
import java.awt.*;

public class ProfilPanel extends JPanel {

    public ProfilPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        Korisnik k = Aplikacija.korisnik();

        JLabel naslov = new JLabel(Aplikacija.t("Moj profil", "My profile"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        add(naslov, BorderLayout.NORTH);

        JTextField ime = new JTextField(k.getIme());
        JTextField prezime = new JTextField(k.getPrezime());
        JTextField email = new JTextField(k.getEmail());
        JComboBox<String> sport = new JComboBox<>(new String[]{"-", "Mali fudbal", "Fudbal", "Košarka",
                "Stoni tenis", "E-sport (FIFA)"});
        sport.setSelectedItem(k.getOmiljeniSport().isEmpty() ? "-" : k.getOmiljeniSport());
        JButton sacuvaj = new JButton(Aplikacija.t("Sačuvaj izmjene", "Save changes"));

        JPanel forma = new JPanel(new GridLayout(0, 2, 10, 10));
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
            k.setIme(ime.getText().trim());
            k.setPrezime(prezime.getText().trim());
            k.setEmail(email.getText().trim());
            k.setOmiljeniSport("-".equals(sport.getSelectedItem()) ? "" : (String) sport.getSelectedItem());
            Aplikacija.sacuvaj();
            Aplikacija.poruka(Aplikacija.t("Podaci su sačuvani.", "Changes saved."));
        });

        // promjena lozinke
        JPasswordField stara = new JPasswordField();
        JPasswordField nova = new JPasswordField();
        JButton promijeni = new JButton(Aplikacija.t("Promijeni lozinku", "Change password"));
        JPanel lozinka = new JPanel(new GridLayout(0, 2, 10, 10));
        lozinka.setBorder(BorderFactory.createTitledBorder(Aplikacija.t("Lozinka", "Password")));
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

        JPanel sredina = new JPanel(new GridLayout(2, 1, 10, 20));
        sredina.add(forma);
        sredina.add(lozinka);
        JPanel omot = new JPanel(new BorderLayout());
        omot.add(sredina, BorderLayout.NORTH);
        add(omot, BorderLayout.CENTER);
    }
}
