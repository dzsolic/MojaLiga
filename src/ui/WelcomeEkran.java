package ui;

import javax.swing.*;
import java.awt.*;

public class WelcomeEkran extends JFrame {
    private int trenutni = 0;

    public WelcomeEkran() {
        setTitle("MojaLiga");
        setIconImage(Aplikacija.ikona());
        setSize(720, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pozadina = new JPanel(new BorderLayout(16, 16));
        pozadina.setBackground(UIStil.pozadina());
        pozadina.setBorder(BorderFactory.createEmptyBorder(24, 28, 20, 28));

        String[][] slajdovi = {
                {Aplikacija.t("Napravi turnir", "Create a tournament"),
                        Aplikacija.t("Kreiraj ligu ili kup za svoju raju za nekoliko klikova.",
                                "Create a league or a cup for your friends in a few clicks.")},
                {Aplikacija.t("Nasumično izvlačenje", "Random draw"),
                        Aplikacija.t("Automatski raspored utakmica i izvlačenje parova kao u playoffu.",
                                "Automatic fixtures and a playoff-style draw.")},
                {Aplikacija.t("Prati rezultate", "Follow the results"),
                        Aplikacija.t("Tabela, strijelci i historija turnira na jednom mjestu.",
                                "Table, top scorers and tournament history in one place.")}
        };

        CardLayout kartice = new CardLayout();
        JPanel centar = new JPanel(kartice);
        centar.setOpaque(false);

        for (int i = 0; i < slajdovi.length; i++) {
            UIUkras.Gradijent k = new UIUkras.Gradijent(26);
            k.setLayout(new BorderLayout(20, 0));
            k.setBorder(BorderFactory.createEmptyBorder(12, 28, 12, 24));
            k.add(new UIUkras.Ilustracija(new int[]{0, 3, 4}[i], 190, false), BorderLayout.WEST);
            JLabel l = new JLabel("<html><div style='width:250px'>"
                    + "<h1 style='margin-bottom:10px;'>" + slajdovi[i][0] + "</h1>"
                    + "<p style='font-size:14px;'>" + slajdovi[i][1] + "</p></div></html>");
            l.setForeground(Color.WHITE);
            k.add(l, BorderLayout.CENTER);
            centar.add(k, "s" + i);
        }

        JLabel tacke = new JLabel("", SwingConstants.CENTER);
        tacke.setForeground(UIStil.akcent());
        tacke.setFont(tacke.getFont().deriveFont(18f));

        UIStil.Dugme nazad = UIStil.sekundarno(Aplikacija.t("Nazad", "Back"));
        UIStil.Dugme dalje = UIStil.primarno(Aplikacija.t("Dalje", "Next"));
        UIStil.Dugme preskoci = UIStil.sekundarno(Aplikacija.t("Preskoči", "Skip"));

        Runnable osvjezi = () -> {
            kartice.show(centar, "s" + trenutni);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < slajdovi.length; i++) sb.append(i == trenutni ? "●  " : "○  ");
            tacke.setText(sb.toString());
            nazad.setEnabled(trenutni > 0);
            dalje.setText(trenutni == slajdovi.length - 1
                    ? Aplikacija.t("Počni", "Start") : Aplikacija.t("Dalje", "Next"));
        };

        nazad.addActionListener(e -> { trenutni--; osvjezi.run(); });
        dalje.addActionListener(e -> {
            if (trenutni == slajdovi.length - 1) otvoriLogin();
            else { trenutni++; osvjezi.run(); }
        });
        preskoci.addActionListener(e -> otvoriLogin());

        JPanel dno = new JPanel(new BorderLayout());
        dno.setOpaque(false);
        dno.add(preskoci, BorderLayout.WEST);
        dno.add(tacke, BorderLayout.CENTER);
        JPanel desno = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        desno.setOpaque(false);
        desno.add(nazad);
        desno.add(dalje);
        dno.add(desno, BorderLayout.EAST);

        pozadina.add(centar, BorderLayout.CENTER);
        pozadina.add(dno, BorderLayout.SOUTH);
        setContentPane(pozadina);
        osvjezi.run();
    }

    private void otvoriLogin() {
        dispose();
        new LoginEkran().setVisible(true);
    }
}