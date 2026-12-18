package ui;

import model.*;
import service.Kup;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardPanel extends JPanel {

    public DashboardPanel(GlavniProzor glavni) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        List<Turnir> turniri = Aplikacija.podaci.getTurniri();
        int aktivni = 0, ekipe = 0;
        for (Turnir t : turniri) {
            if (Aplikacija.pobjednik(t) == null) aktivni++;
            ekipe += t.getEkipe().size();
        }

        JLabel pozdrav = new JLabel(Aplikacija.t("Zdravo, ", "Hello, ") + Aplikacija.korisnik().getIme() + "!");
        pozdrav.setFont(pozdrav.getFont().deriveFont(Font.BOLD, 26f));
        pozdrav.setForeground(UIStil.tekst());

        JPanel kartice = new JPanel(new GridLayout(1, 3, 14, 14));
        kartice.setOpaque(false);
        kartice.add(statKartica(String.valueOf(aktivni), Aplikacija.t("Aktivnih turnira", "Active tournaments")));
        kartice.add(statKartica(String.valueOf(turniri.size()), Aplikacija.t("Ukupno turnira", "Total tournaments")));
        kartice.add(statKartica(String.valueOf(ekipe), Aplikacija.t("Ekipa / igrača", "Teams / players")));

        JPanel vrh = new JPanel(new BorderLayout(12, 12));
        vrh.setOpaque(false);
        vrh.add(pozdrav, BorderLayout.NORTH);
        vrh.add(kartice, BorderLayout.CENTER);
        add(vrh, BorderLayout.NORTH);

        // Lijevo: lista turnira u zaobljenoj kartici
        JList<Turnir> lista = new JList<>(turniri.toArray(new Turnir[0]));
        UIStil.stilizujListu(lista);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));

        UIStil.Kartica lijevo = new UIStil.Kartica(18);
        lijevo.setLayout(new BorderLayout(10, 10));
        JLabel naslovTurnira = new JLabel(Aplikacija.t("Moji turniri", "My tournaments"));
        naslovTurnira.setFont(naslovTurnira.getFont().deriveFont(Font.BOLD, 16f));
        naslovTurnira.setForeground(UIStil.tekst());
        lijevo.add(naslovTurnira, BorderLayout.NORTH);
        lijevo.add(scroll, BorderLayout.CENTER);

        UIStil.Dugme otvori = UIStil.primarno(Aplikacija.t("Otvori", "Open"));
        UIStil.Dugme novi = UIStil.sekundarno("+ " + Aplikacija.t("Novi turnir", "New tournament"));
        UIStil.Dugme obrisi = UIStil.opasno(Aplikacija.t("Obriši", "Delete"));

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        dugmad.setOpaque(false);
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

        // Desno: naredne utakmice i zadnji rezultati
        JPanel desno = new JPanel(new GridLayout(2, 1, 14, 14));
        desno.setOpaque(false);
        desno.add(listaKartica(Aplikacija.t("Naredne utakmice", "Upcoming matches"), naredne(turniri)));
        desno.add(listaKartica(Aplikacija.t("Zadnji rezultati", "Latest results"), zadnji(turniri)));

        JPanel centar = new JPanel(new GridLayout(1, 2, 14, 14));
        centar.setOpaque(false);
        centar.add(lijevo);
        centar.add(desno);
        add(centar, BorderLayout.CENTER);
    }

    private JPanel statKartica(String broj, String opis) {
        UIStil.Kartica p = new UIStil.Kartica(18);
        p.setLayout(new GridLayout(0, 1, 0, 4));
        JLabel b = new JLabel(broj);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 34f));
        b.setForeground(UIStil.PRIMARNA);
        JLabel o = new JLabel(opis);
        o.setForeground(UIStil.tekstSivi());
        p.add(b);
        p.add(o);
        return p;
    }

    private JPanel listaKartica(String naslov, List<String> stavke) {
        UIStil.Kartica p = new UIStil.Kartica(18);
        p.setLayout(new BorderLayout(8, 8));
        JLabel n = new JLabel(naslov);
        n.setFont(n.getFont().deriveFont(Font.BOLD, 16f));
        n.setForeground(UIStil.tekst());
        p.add(n, BorderLayout.NORTH);

        JList<String> l = new JList<>(stavke.toArray(new String[0]));
        UIStil.stilizujListu(l);
        JScrollPane s = new JScrollPane(l);
        s.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        p.add(s, BorderLayout.CENTER);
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