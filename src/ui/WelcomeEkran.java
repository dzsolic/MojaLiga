package ui;

import javax.swing.*;
import java.awt.*;

public class WelcomeEkran extends JFrame {
    private int trenutni = 0;

    public WelcomeEkran() {
        setTitle("MojaLiga");
        setIconImage(Aplikacija.ikona());
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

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
        for (int i = 0; i < slajdovi.length; i++) {
            JLabel l = new JLabel("<html><div style='text-align:center;width:420px'>"
                    + "<h1>" + slajdovi[i][0] + "</h1><p>" + slajdovi[i][1] + "</p></div></html>",
                    SwingConstants.CENTER);
            centar.add(l, "s" + i);
        }

        JLabel tacke = new JLabel("", SwingConstants.CENTER);
        JButton nazad = new JButton(Aplikacija.t("Nazad", "Back"));
        JButton dalje = new JButton(Aplikacija.t("Dalje", "Next"));
        JButton preskoci = new JButton(Aplikacija.t("Preskoči", "Skip"));

        Runnable osvjezi = () -> {
            kartice.show(centar, "s" + trenutni);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < slajdovi.length; i++) sb.append(i == trenutni ? "● " : "○ ");
            tacke.setText(sb.toString());
            nazad.setEnabled(trenutni > 0);
            dalje.setText(trenutni == slajdovi.length - 1
                    ? Aplikacija.t("Počni", "Start") : Aplikacija.t("Dalje", "Next"));
        };

        nazad.addActionListener(e -> { trenutni--; osvjezi.run(); });
        dalje.addActionListener(e -> {
            if (trenutni == slajdovi.length - 1) {
                otvoriLogin();
            } else {
                trenutni++;
                osvjezi.run();
            }
        });
        preskoci.addActionListener(e -> otvoriLogin());

        JPanel dno = new JPanel(new BorderLayout());
        dno.setBorder(BorderFactory.createEmptyBorder(10, 20, 15, 20));
        dno.add(preskoci, BorderLayout.WEST);
        dno.add(tacke, BorderLayout.CENTER);
        JPanel desno = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        desno.add(nazad);
        desno.add(dalje);
        dno.add(desno, BorderLayout.EAST);

        add(centar, BorderLayout.CENTER);
        add(dno, BorderLayout.SOUTH);
        osvjezi.run();
    }

    private void otvoriLogin() {
        dispose();
        new LoginEkran().setVisible(true);
    }
}
