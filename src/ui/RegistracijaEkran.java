package ui;

import javax.swing.*;
import java.awt.*;

public class RegistracijaEkran extends JDialog {

    public RegistracijaEkran(JFrame roditelj) {
        super(roditelj, Aplikacija.t("Registracija", "Registration"), true);
        setSize(420, 520);
        setLocationRelativeTo(roditelj);

        JTextField korisnicko = new JTextField();
        JPasswordField lozinka = new JPasswordField();
        JTextField ime = new JTextField();
        JTextField prezime = new JTextField();
        JTextField email = new JTextField();
        JCheckBox organizator = new JCheckBox(Aplikacija.t(
                "Organizator turnira (može kreirati i uređivati turnire)",
                "Tournament organizer (can create and edit tournaments)"));
        JButton registruj = new JButton(Aplikacija.t("Registruj se", "Register"));

        JPanel p = new JPanel(new GridLayout(0, 1, 6, 6));
        p.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        p.add(new JLabel(Aplikacija.t("Korisničko ime", "Username")));
        p.add(korisnicko);
        p.add(new JLabel(Aplikacija.t("Lozinka (najmanje 6 znakova)", "Password (min. 6 characters)")));
        p.add(lozinka);
        p.add(new JLabel(Aplikacija.t("Ime", "First name")));
        p.add(ime);
        p.add(new JLabel(Aplikacija.t("Prezime", "Last name")));
        p.add(prezime);
        p.add(new JLabel("E-mail"));
        p.add(email);
        p.add(organizator);
        p.add(registruj);
        add(p);

        registruj.addActionListener(e -> {
            boolean ok = Aplikacija.auth.registruj(korisnicko.getText().trim(),
                    new String(lozinka.getPassword()), ime.getText().trim(),
                    prezime.getText().trim(), email.getText().trim(), organizator.isSelected());
            if (!ok) {
                Aplikacija.poruka(Aplikacija.t(
                        "Korisničko ime je zauzeto/prazno ili je lozinka kraća od 6 znakova.",
                        "Username is taken/empty or the password is shorter than 6 characters."));
                return;
            }
            Aplikacija.sacuvaj();
            Aplikacija.poruka(Aplikacija.t("Registracija uspješna. Sada se prijavite.",
                    "Registration successful. Please log in."));
            dispose();
        });
    }
}
