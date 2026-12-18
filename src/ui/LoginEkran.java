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
        setSize(480, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(UIStil.pozadina());

        UIStil.Kartica kartica = new UIStil.Kartica(22);
        kartica.setLayout(new GridLayout(0, 1, 8, 10));
        kartica.setPreferredSize(new Dimension(360, 380));

        JLabel naslov = new JLabel(Aplikacija.t("Prijava", "Login"), SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 26f));
        naslov.setForeground(UIStil.tekst());

        UIStil.stilizujPolje(korisnickoIme);
        UIStil.stilizujPolje(lozinka);

        UIStil.Dugme prijavi = UIStil.primarno(Aplikacija.t("Prijavi se", "Log in"));
        UIStil.Dugme registruj = UIStil.sekundarno(Aplikacija.t("Registruj se", "Register"));

        kartica.add(naslov);
        kartica.add(new JLabel(Aplikacija.t("Korisničko ime", "Username")));
        kartica.add(korisnickoIme);
        kartica.add(new JLabel(Aplikacija.t("Lozinka", "Password")));
        kartica.add(lozinka);
        kartica.add(prijavi);
        kartica.add(registruj);

        pozadina.add(kartica);
        add(pozadina);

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