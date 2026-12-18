package ui;

import model.Turnir;

import javax.swing.*;
import java.awt.*;

public class GlavniProzor extends JFrame {
    private final JPanel sadrzaj = new JPanel(new BorderLayout());

    public GlavniProzor() {
        setTitle("MojaLiga - " + Aplikacija.korisnik().getIme());
        setIconImage(Aplikacija.ikona());
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel meni = new JPanel();
        meni.setLayout(new BoxLayout(meni, BoxLayout.Y_AXIS));
        meni.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        dodajStavku(meni, Aplikacija.t("Početna", "Home"), this::prikaziDashboard);
        dodajStavku(meni, Aplikacija.t("Novi turnir", "New tournament"),
                () -> prikazi(new NoviTurnirPanel(this)));
        dodajStavku(meni, Aplikacija.t("Moj profil", "My profile"),
                () -> prikazi(new ProfilPanel()));
        dodajStavku(meni, Aplikacija.t("Poslovni profil", "Business profile"),
                () -> prikazi(new PoslovniPanel()));
        dodajStavku(meni, Aplikacija.t("Postavke", "Settings"),
                () -> prikazi(new PostavkePanel(this)));
        dodajStavku(meni, Aplikacija.t("O aplikaciji", "About"),
                () -> prikazi(new OAplikaciji()));
        meni.add(Box.createVerticalGlue());
        dodajStavku(meni, Aplikacija.t("Odjava", "Log out"), () -> {
            Aplikacija.auth.odjavi();
            dispose();
            new LoginEkran().setVisible(true);
        });

        add(meni, BorderLayout.WEST);
        add(sadrzaj, BorderLayout.CENTER);
        prikaziDashboard();
    }

    private void dodajStavku(JPanel meni, String tekst, Runnable akcija) {
        JButton b = new JButton(tekst);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.addActionListener(e -> akcija.run());
        meni.add(b);
        meni.add(Box.createVerticalStrut(8));
    }

    public void prikazi(JPanel panel) {
        sadrzaj.removeAll();
        sadrzaj.add(panel, BorderLayout.CENTER);
        sadrzaj.revalidate();
        sadrzaj.repaint();
    }

    public void prikaziDashboard() { prikazi(new DashboardPanel(this)); }

    public void otvoriTurnir(Turnir t) { prikazi(new TurnirPanel(this, t)); }
}
