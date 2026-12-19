package ui;

import javax.swing.*;
import java.awt.*;

public class RegistracijaEkran extends JDialog {

    public RegistracijaEkran(JFrame roditelj) {
        super(roditelj, Aplikacija.t("Registracija", "Registration"), true);
        setSize(480, 620);
        setLocationRelativeTo(roditelj);

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(UIStil.pozadina());

        UIStil.Kartica kartica = new UIStil.Kartica(22);
        kartica.setLayout(new GridLayout(0, 1, 6, 8));
        kartica.setPreferredSize(new Dimension(390, 540));

        JLabel naslov = new JLabel(Aplikacija.t("Registracija", "Registration"), SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());

        JTextField korisnicko = UIStil.stilizujPolje(new JTextField());
        JPasswordField lozinka = new JPasswordField();
        UIStil.stilizujPolje(lozinka);
        JTextField ime = UIStil.stilizujPolje(new JTextField());
        JTextField prezime = UIStil.stilizujPolje(new JTextField());
        JTextField email = UIStil.stilizujPolje(new JTextField());

        JCheckBox organizator = new JCheckBox(Aplikacija.t(
                "Organizator turnira (kreiranje i uređivanje)",
                "Tournament organizer (create and edit)"));
        organizator.setOpaque(false);
        organizator.setForeground(UIStil.tekst());

        UIStil.Dugme registruj = UIStil.primarno(Aplikacija.t("Registruj se", "Register"));

        kartica.add(naslov);
        kartica.add(new JLabel(Aplikacija.t("Korisničko ime", "Username")));
        kartica.add(korisnicko);
        kartica.add(new JLabel(Aplikacija.t("Lozinka (min. 6 znakova)", "Password (min. 6 chars)")));
        kartica.add(lozinka);
        kartica.add(new JLabel(Aplikacija.t("Ime", "First name")));
        kartica.add(ime);
        kartica.add(new JLabel(Aplikacija.t("Prezime", "Last name")));
        kartica.add(prezime);
        kartica.add(new JLabel("E-mail"));
        kartica.add(email);
        kartica.add(organizator);
        kartica.add(registruj);

        pozadina.add(kartica);
        add(pozadina);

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

    @Override
    public void setVisible(boolean b) {
        if (b) UIStil.stilizujSve(getContentPane());
        super.setVisible(b);
    }
}
