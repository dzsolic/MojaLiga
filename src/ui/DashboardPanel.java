package ui;

import model.*;
import service.Kup;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardPanel extends JPanel {

    public DashboardPanel(GlavniProzor glavni) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        List<Turnir> turniri = Aplikacija.podaci.getTurniri();
        int aktivni = 0, ekipe = 0;
        for (Turnir t : turniri) {
            if (Aplikacija.pobjednik(t) == null) aktivni++;
            ekipe += t.getEkipe().size();
        }

        JLabel pozdrav = new JLabel(Aplikacija.t("Zdravo, ", "Hello, ")
                + Aplikacija.korisnik().getIme() + "!");
        pozdrav.setFont(pozdrav.getFont().deriveFont(Font.BOLD, 26f));

        JPanel kartice = new JPanel(new GridLayout(1, 3, 10, 10));
        kartice.add(kartica(String.valueOf(aktivni), Aplikacija.t("aktivnih turnira", "active tournaments")));
        kartice.add(kartica(String.valueOf(turniri.size()), Aplikacija.t("ukupno turnira", "total tournaments")));
        kartice.add(kartica(String.valueOf(ekipe), Aplikacija.t("ekipa/igrača", "teams/players")));

        JPanel vrh = new JPanel(new BorderLayout(10, 10));
        vrh.add(pozdrav, BorderLayout.NORTH);
        vrh.add(kartice, BorderLayout.CENTER);
        add(vrh, BorderLayout.NORTH);

        // lijevo: lista turnira
        JList<Turnir> lista = new JList<>(turniri.toArray(new Turnir[0]));
        JPanel lijevo = new JPanel(new BorderLayout(5, 5));
        lijevo.setBorder(BorderFactory.createTitledBorder(Aplikacija.t("Moji turniri", "My tournaments")));
        lijevo.add(new JScrollPane(lista), BorderLayout.CENTER);

        JButton otvori = new JButton(Aplikacija.t("Otvori", "Open"));
        JButton novi = new JButton("+ " + Aplikacija.t("Novi turnir", "New tournament"));
        JButton obrisi = new JButton(Aplikacija.t("Obriši", "Delete"));
        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dugmad.add(otvori);
        if (Aplikacija.organizator()) {
            dugmad.add(novi);
            dugmad.add(obrisi);
        }
        lijevo.add(dugmad, BorderLayout.SOUTH);

        otvori.addActionListener(e -> {
            if (lista.getSelectedValue() != null) glavni.otvoriTurnir(lista.getSelectedValue());
        });
        lista.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2 && lista.getSelectedValue() != null) {
                    glavni.otvoriTurnir(lista.getSelectedValue());
                }
            }
        });
        novi.addActionListener(e -> glavni.prikazi(new NoviTurnirPanel(glavni)));
        obrisi.addActionListener(e -> {
            Turnir t = lista.getSelectedValue();
            if (t == null) return;
            int odg = JOptionPane.showConfirmDialog(this,
                    Aplikacija.t("Obrisati turnir \"", "Delete tournament \"") + t.getNaziv() + "\"?",
                    "MojaLiga", JOptionPane.YES_NO_OPTION);
            if (odg == JOptionPane.YES_OPTION) {
                Aplikacija.podaci.getTurniri().remove(t);
                Aplikacija.sacuvaj();
                glavni.prikaziDashboard();
            }
        });

        // desno: naredne utakmice i zadnji rezultati
        JPanel desno = new JPanel(new GridLayout(2, 1, 10, 10));
        desno.add(listaPanel(Aplikacija.t("Naredne utakmice", "Upcoming matches"), naredne(turniri)));
        desno.add(listaPanel(Aplikacija.t("Zadnji rezultati", "Latest results"), zadnji(turniri)));

        JPanel centar = new JPanel(new GridLayout(1, 2, 10, 10));
        centar.add(lijevo);
        centar.add(desno);
        add(centar, BorderLayout.CENTER);
    }

    private JPanel kartica(String broj, String opis) {
        JPanel p = new JPanel(new GridLayout(0, 1));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        JLabel b = new JLabel(broj);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 32f));
        p.add(b);
        p.add(new JLabel(opis));
        return p;
    }

    private JPanel listaPanel(String naslov, List<String> stavke) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(naslov));
        p.add(new JScrollPane(new JList<>(stavke.toArray(new String[0]))), BorderLayout.CENTER);
        return p;
    }

    private List<String> naredne(List<Turnir> turniri) {
        List<String> r = new ArrayList<>();
        for (Turnir t : turniri) {
            if (t.isKup()) {
                KupKolo kolo = new Kup().posljednjeKolo(t);
                if (kolo == null) continue;
                for (KupPar p : kolo.getParovi()) {
                    if (!p.zavrsen()) r.add(t.getNaziv() + ": " + p.getEkipa1() + " - " + p.getEkipa2());
                }
            } else {
                for (Utakmica u : t.getUtakmice()) {
                    if (!u.isOdigrana()) r.add(t.getNaziv() + ": " + u.getDomaci() + " - " + u.getGost());
                }
            }
        }
        return r.size() > 8 ? r.subList(0, 8) : r;
    }

    private List<String> zadnji(List<Turnir> turniri) {
        List<String> r = new ArrayList<>();
        for (Turnir t : turniri) {
            if (t.isKup()) {
                for (KupKolo k : t.getKupKola()) {
                    for (KupPar p : k.getParovi()) {
                        if (p.getPrva().isOdigrana()) r.add(t.getNaziv() + ": " + p.getPrva());
                    }
                }
            } else {
                for (Utakmica u : t.getUtakmice()) {
                    if (u.isOdigrana()) r.add(t.getNaziv() + ": " + u);
                }
            }
        }
        return r.size() > 8 ? r.subList(r.size() - 8, r.size()) : r;
    }
}
