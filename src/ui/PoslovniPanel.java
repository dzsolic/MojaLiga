package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PoslovniPanel extends JPanel {

    public PoslovniPanel() {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        Korisnik k = Aplikacija.korisnik();

        JLabel naslov = new JLabel(Aplikacija.t("Poslovni profil", "Business profile"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());
        add(naslov, BorderLayout.NORTH);

        if (!k.isOrganizator()) {
            UIStil.Kartica c = new UIStil.Kartica(18);
            c.add(new JLabel(Aplikacija.t("Poslovni profil je dostupan samo organizatorima.",
                    "The business profile is only available to organizers.")));
            add(c, BorderLayout.CENTER);
            return;
        }

        JTextField klub = UIStil.stilizujPolje(new JTextField(k.getNazivKluba()));
        JTextArea usluge = new JTextArea(k.getUsluge(), 4, 20);
        usluge.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        JTextArea billing = new JTextArea(k.getBilling(), 4, 20);
        billing.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        UIStil.Dugme sacuvaj = UIStil.primarno(Aplikacija.t("Sačuvaj", "Save"));

        UIStil.Kartica forma = new UIStil.Kartica(18);
        forma.setLayout(new GridLayout(0, 1, 8, 8));
        forma.add(new JLabel(Aplikacija.t("Naziv kluba / sale / igraonice", "Club / venue name")));
        forma.add(klub);
        forma.add(new JLabel(Aplikacija.t("Lista usluga", "Services")));
        JScrollPane s1 = new JScrollPane(usluge);
        s1.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        forma.add(s1);
        forma.add(new JLabel(Aplikacija.t("Billing: podaci za naplatu i kotizacije", "Billing details")));
        JScrollPane s2 = new JScrollPane(billing);
        s2.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        forma.add(s2);
        forma.add(sacuvaj);

        sacuvaj.addActionListener(e -> {
            k.setNazivKluba(klub.getText().trim());
            k.setUsluge(usluge.getText());
            k.setBilling(billing.getText());
            Aplikacija.sacuvaj();
            Aplikacija.poruka(Aplikacija.t("Podaci su sačuvani.", "Changes saved."));
        });

        List<String> historija = new ArrayList<>();
        for (Turnir t : Aplikacija.podaci.getTurniri()) {
            Ekipa p = Aplikacija.pobjednik(t);
            historija.add(t.getNaziv() + " (" + t.getSport() + ") - "
                    + (p == null ? Aplikacija.t("u toku", "in progress")
                    : Aplikacija.t("pobjednik: ", "winner: ") + p));
        }
        JList<String> hLista = new JList<>(historija.toArray(new String[0]));
        UIStil.stilizujListu(hLista);
        JScrollPane s3 = new JScrollPane(hLista);
        s3.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));

        UIStil.Kartica hist = new UIStil.Kartica(18);
        hist.setLayout(new BorderLayout(10, 10));
        JLabel hNaslov = new JLabel(Aplikacija.t("Historija turnira", "Tournament history"));
        hNaslov.setFont(hNaslov.getFont().deriveFont(Font.BOLD, 16f));
        hNaslov.setForeground(UIStil.tekst());
        hist.add(hNaslov, BorderLayout.NORTH);
        hist.add(s3, BorderLayout.CENTER);

        JPanel centar = new JPanel(new GridLayout(1, 2, 16, 16));
        centar.setOpaque(false);
        centar.add(forma);
        centar.add(hist);
        add(centar, BorderLayout.CENTER);
    }
}