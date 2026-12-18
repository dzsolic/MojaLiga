package ui;

import model.Korisnik;

import javax.swing.*;
import java.awt.*;

public class LoginEkran extends JFrame {
    private final JTextField korisnickoIme = new JTextField(20);
    private final JPasswordField lozinka = new JPasswordField(20);

    public LoginEkran() {
        setTitle("MojaLiga - " + Aplikacija.t("Prijava", "Login"));
        setIconImage(Aplikacija.ikona());
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(0, 1, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel naslov = new JLabel(Aplikacija.t("Prijava", "Login"), SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 26f));
        JButton prijavi = new JButton(Aplikacija.t("Prijavi se", "Log in"));
        JButton registruj = new JButton(Aplikacija.t("Registruj se", "Register"));

        p.add(naslov);
        p.add(new JLabel(Aplikacija.t("Korisničko ime", "Username")));
        p.add(korisnickoIme);
        p.add(new JLabel(Aplikacija.t("Lozinka", "Password")));
        p.add(lozinka);
        p.add(prijavi);
        p.add(registruj);
        add(p);

        prijavi.addActionListener(e -> prijava());
        lozinka.addActionListener(e -> prijava());
        registruj.addActionListener(e -> new RegistracijaEkran(this).setVisible(true));
        getRootPane().setDefaultButton(prijavi);
    }

    private void prijava() {
        Korisnik k = Aplikacija.auth.prijavi(korisnickoIme.getText().trim(),
                new String(lozinka.getPassword()));
        if (k == null) {
            Aplikacija.poruka(Aplikacija.t("Pogrešno korisničko ime ili lozinka.",
                    "Wrong username or password."));
            return;
        }
        dispose();
        new GlavniProzor().setVisible(true);
    }
}
