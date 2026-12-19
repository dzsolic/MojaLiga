package ui;

import model.Turnir;

import javax.swing.*;
import java.awt.*;

public class GlavniProzor extends JFrame {
    private final JPanel sadrzaj = new JPanel(new BorderLayout());
    private final java.util.List<UIStil.Dugme> stavke = new java.util.ArrayList<>();
    private UIStil.Dugme pocetna;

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
        UIUkras.Gradijent meni = new UIUkras.Gradijent(0);
        meni.setLayout(new BoxLayout(meni, BoxLayout.Y_AXIS));
        meni.setPreferredSize(new Dimension(230, 0));
        meni.setBorder(BorderFactory.createEmptyBorder(20, 14, 20, 14));

        JLabel logo = new JLabel("  MojaLiga", new ImageIcon(Aplikacija.ikona().getScaledInstance(32, 32, Image.SCALE_SMOOTH)), SwingConstants.LEFT);
        logo.setFont(logo.getFont().deriveFont(Font.BOLD, 20f));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        meni.add(logo);
        meni.add(Box.createVerticalStrut(24));

        pocetna = dodajStavku(meni, Aplikacija.t("Početna", "Home"), this::prikaziDashboard);
        dodajStavku(meni, Aplikacija.t("Novi turnir", "New tournament"), () -> prikazi(new NoviTurnirPanel(this)));
        dodajStavku(meni, Aplikacija.t("Moj profil", "My profile"), () -> prikazi(new ProfilPanel()));
        dodajStavku(meni, Aplikacija.t("Poslovni profil", "Business profile"), () -> prikazi(new PoslovniPanel()));
        dodajStavku(meni, Aplikacija.t("Postavke", "Settings"), () -> prikazi(new PostavkePanel(this)));
        dodajStavku(meni, Aplikacija.t("O aplikaciji", "About"), () -> prikazi(new OAplikaciji()));

        meni.add(Box.createVerticalGlue());

        // podaci o prijavljenom korisniku
        JLabel korisnik = new JLabel("<html><b>" + Aplikacija.korisnik().getIme() + " "
                + Aplikacija.korisnik().getPrezime() + "</b><br><span style='color:#b9ddcb'>"
                + (Aplikacija.korisnik().isOrganizator()
                ? Aplikacija.t("Organizator", "Organizer") : Aplikacija.t("Korisnik", "User"))
                + "</span></html>");
        korisnik.setForeground(Color.WHITE);
        korisnik.setAlignmentX(Component.LEFT_ALIGNMENT);
        korisnik.setBorder(BorderFactory.createEmptyBorder(0, 6, 12, 0));
        meni.add(korisnik);

        UIStil.Dugme odjava = new UIStil.Dugme(Aplikacija.t("Odjava", "Log out"),
                new Color(255, 255, 255, 32), new Color(255, 255, 255, 72), Color.WHITE, 14);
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

    private UIStil.Dugme dodajStavku(JPanel meni, String tekst, Runnable akcija) {
        UIStil.Dugme b = UIStil.meniStavka(tekst);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        b.addActionListener(e -> {
            oznaci(b);
            akcija.run();
        });
        stavke.add(b);
        meni.add(b);
        meni.add(Box.createVerticalStrut(4));
        return b;
    }

    // označi aktivnu stavku menija
    private void oznaci(UIStil.Dugme aktivna) {
        for (UIStil.Dugme d : stavke) d.setAktivno(d == aktivna);
    }

    public void prikazi(JPanel panel) {
        UIStil.stilizujSve(panel);
        sadrzaj.removeAll();
        sadrzaj.add(panel, BorderLayout.CENTER);
        sadrzaj.revalidate();
        sadrzaj.repaint();
    }

    public void prikaziDashboard() {
        oznaci(pocetna);
        prikazi(new DashboardPanel(this));
    }

    public void otvoriTurnir(Turnir t) {
        oznaci(pocetna);
        prikazi(new TurnirPanel(this, t));
    }
}