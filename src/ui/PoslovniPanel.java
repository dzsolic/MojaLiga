package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PoslovniPanel extends JPanel {

    public PoslovniPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        Korisnik k = Aplikacija.korisnik();

        JLabel naslov = new JLabel(Aplikacija.t("Poslovni profil", "Business profile"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        add(naslov, BorderLayout.NORTH);

        if (!k.isOrganizator()) {
            add(new JLabel(Aplikacija.t("Poslovni profil je dostupan samo organizatorima.",
                    "The business profile is only available to organizers.")), BorderLayout.CENTER);
            return;
        }

        JTextField klub = new JTextField(k.getNazivKluba());
        JTextArea usluge = new JTextArea(k.getUsluge(), 4, 20);
        JTextArea billing = new JTextArea(k.getBilling(), 4, 20);
        JButton sacuvaj = new JButton(Aplikacija.t("Sačuvaj", "Save"));

        JPanel forma = new JPanel(new GridLayout(0, 1, 5, 5));
        forma.add(new JLabel(Aplikacija.t("Naziv kluba / sale / igraonice", "Club / venue name")));
        forma.add(klub);
        forma.add(new JLabel(Aplikacija.t("Lista usluga (npr. organizacija turnira, najam termina)",
                "Services (e.g. tournament organization, venue rental)")));
        forma.add(new JScrollPane(usluge));
        forma.add(new JLabel(Aplikacija.t("Billing: podaci za naplatu i evidencija kotizacija",
                "Billing details and entry fee records")));
        forma.add(new JScrollPane(billing));
        forma.add(sacuvaj);

        sacuvaj.addActionListener(e -> {
            k.setNazivKluba(klub.getText().trim());
            k.setUsluge(usluge.getText());
            k.setBilling(billing.getText());
            Aplikacija.sacuvaj();
            Aplikacija.poruka(Aplikacija.t("Podaci su sačuvani.", "Changes saved."));
        });

        // historija turnira
        List<String> historija = new ArrayList<>();
        for (Turnir t : Aplikacija.podaci.getTurniri()) {
            Ekipa p = Aplikacija.pobjednik(t);
            historija.add(t.getNaziv() + " (" + t.getSport() + ") - "
                    + (p == null ? Aplikacija.t("u toku", "in progress")
                    : Aplikacija.t("pobjednik: ", "winner: ") + p));
        }
        JPanel hist = new JPanel(new BorderLayout());
        hist.setBorder(BorderFactory.createTitledBorder(Aplikacija.t("Historija turnira", "Tournament history")));
        hist.add(new JScrollPane(new JList<>(historija.toArray(new String[0]))), BorderLayout.CENTER);

        JPanel centar = new JPanel(new GridLayout(1, 2, 20, 10));
        centar.add(forma);
        centar.add(hist);
        add(centar, BorderLayout.CENTER);
    }
}
