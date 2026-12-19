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
        setSize(940, 560);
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

        // lijeva zelena strana s lopticom i sloganom
        UIUkras.Gradijent lijevo = new UIUkras.Gradijent(0);
        lijevo.setPreferredSize(new Dimension(400, 0));
        lijevo.setLayout(new GridBagLayout());
        JPanel stub = new JPanel();
        stub.setOpaque(false);
        stub.setLayout(new BoxLayout(stub, BoxLayout.Y_AXIS));
        UIUkras.Ilustracija lopta = new UIUkras.Ilustracija(1, 190, false);
        lopta.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel naziv = new JLabel("MojaLiga");
        naziv.setFont(naziv.getFont().deriveFont(Font.BOLD, 40f));
        naziv.setForeground(Color.WHITE);
        naziv.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel slogan = new JLabel("<html><div style='text-align:center;width:260px'>"
                + Aplikacija.t("Napravi turnir za svoju raju. Raspored, izvlačenje i tabela na jednom mjestu.",
                "Run a tournament for your friends. Fixtures, draw and table in one place.")
                + "</div></html>");
        slogan.setForeground(new Color(210, 235, 222));
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);
        stub.add(lopta);
        stub.add(Box.createVerticalStrut(14));
        stub.add(naziv);
        stub.add(Box.createVerticalStrut(10));
        stub.add(slogan);
        lijevo.add(stub);

        JPanel korijen = new JPanel(new BorderLayout());
        korijen.add(lijevo, BorderLayout.WEST);
        korijen.add(pozadina, BorderLayout.CENTER);
        add(korijen);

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