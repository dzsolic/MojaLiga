package ui;

import model.Turnir;

import javax.swing.*;
import java.awt.*;

public class GlavniProzor extends JFrame {
    private final JPanel sadrzaj = new JPanel(new BorderLayout());

    public GlavniProzor() {
        setTitle("MojaLiga - " + Aplikacija.korisnik().getIme());
        setIconImage(Aplikacija.ikona());
        setSize(1180, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(UIStil.pozadina());
        sadrzaj.setBackground(UIStil.pozadina());

        // Moderan bočni meni
        JPanel meni = new JPanel();
        meni.setLayout(new BoxLayout(meni, BoxLayout.Y_AXIS));
        meni.setBackground(UIStil.kartica());
        meni.setPreferredSize(new Dimension(230, 0));
        meni.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, UIStil.border()),
                BorderFactory.createEmptyBorder(20, 14, 20, 14)
        ));

        JLabel logo = new JLabel("  MojaLiga", new ImageIcon(Aplikacija.ikona().getScaledInstance(32, 32, Image.SCALE_SMOOTH)), SwingConstants.LEFT);
        logo.setFont(logo.getFont().deriveFont(Font.BOLD, 20f));
        logo.setForeground(UIStil.tekst());
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        meni.add(logo);
        meni.add(Box.createVerticalStrut(24));

        dodajStavku(meni, Aplikacija.t("Početna", "Home"), this::prikaziDashboard);
        dodajStavku(meni, Aplikacija.t("Novi turnir", "New tournament"), () -> prikazi(new NoviTurnirPanel(this)));
        dodajStavku(meni, Aplikacija.t("Moj profil", "My profile"), () -> prikazi(new ProfilPanel()));
        dodajStavku(meni, Aplikacija.t("Poslovni profil", "Business profile"), () -> prikazi(new PoslovniPanel()));
        dodajStavku(meni, Aplikacija.t("Postavke", "Settings"), () -> prikazi(new PostavkePanel(this)));
        dodajStavku(meni, Aplikacija.t("O aplikaciji", "About"), () -> prikazi(new OAplikaciji()));

        meni.add(Box.createVerticalGlue());

        UIStil.Dugme odjava = UIStil.opasno(Aplikacija.t("Odjava", "Log out"));
        odjava.setAlignmentX(Component.LEFT_ALIGNMENT);
        odjava.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        odjava.addActionListener(e -> {
            Aplikacija.auth.odjavi();
            dispose();
            new LoginEkran().setVisible(true);
        });
        meni.add(odjava);

        add(meni, BorderLayout.WEST);
        add(sadrzaj, BorderLayout.CENTER);
        prikaziDashboard();
    }

    private void dodajStavku(JPanel meni, String tekst, Runnable akcija) {
        UIStil.Dugme b = UIStil.sekundarno(tekst);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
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