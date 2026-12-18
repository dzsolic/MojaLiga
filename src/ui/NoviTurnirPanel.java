package ui;

import model.*;
import service.Kup;
import service.RasporedLige;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NoviTurnirPanel extends JPanel {
    private final DefaultListModel<String> ekipeModel = new DefaultListModel<>();

    public NoviTurnirPanel(GlavniProzor glavni) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JLabel naslov = new JLabel(Aplikacija.t("Novi turnir", "New tournament"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());
        add(naslov, BorderLayout.NORTH);

        if (!Aplikacija.organizator()) {
            UIStil.Kartica k = new UIStil.Kartica(18);
            k.add(new JLabel(Aplikacija.t("Turnire mogu kreirati samo organizatori.",
                    "Only organizers can create tournaments.")));
            add(k, BorderLayout.CENTER);
            return;
        }

        JTextField nazivPolje = UIStil.stilizujPolje(new JTextField());
        JComboBox<String> sport = new JComboBox<>(new String[]{
                "Mali fudbal", "Fudbal", "Košarka", "Stoni tenis", "E-sport (FIFA)"});
        JComboBox<String> format = new JComboBox<>(new String[]{"Liga", "Kup"});
        JCheckBox uzvratne = new JCheckBox(Aplikacija.t("Uzvratne utakmice", "Return legs"));
        JCheckBox nasumicno = new JCheckBox(Aplikacija.t("Nasumično izvlačenje", "Random draw"), true);
        uzvratne.setOpaque(false);
        nasumicno.setOpaque(false);

        JSpinner bPobjeda = new JSpinner(new SpinnerNumberModel(3, 0, 10, 1));
        JSpinner bNerijeseno = new JSpinner(new SpinnerNumberModel(1, 0, 10, 1));
        JSpinner bPoraz = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

        UIStil.Kartica formaKartica = new UIStil.Kartica(18);
        formaKartica.setLayout(new GridLayout(0, 2, 10, 12));
        formaKartica.add(new JLabel(Aplikacija.t("Naziv turnira", "Tournament name")));
        formaKartica.add(nazivPolje);
        formaKartica.add(new JLabel(Aplikacija.t("Sport", "Sport")));
        formaKartica.add(sport);
        formaKartica.add(new JLabel(Aplikacija.t("Format (liga/kup)", "Format (league/cup)")));
        formaKartica.add(format);
        formaKartica.add(new JLabel(Aplikacija.t("Bodovi za pobjedu", "Points for a win")));
        formaKartica.add(bPobjeda);
        formaKartica.add(new JLabel(Aplikacija.t("Bodovi za neriješeno", "Points for a draw")));
        formaKartica.add(bNerijeseno);
        formaKartica.add(new JLabel(Aplikacija.t("Bodovi za poraz", "Points for a loss")));
        formaKartica.add(bPoraz);
        formaKartica.add(uzvratne);
        formaKartica.add(nasumicno);

        JList<String> lista = new JList<>(ekipeModel);
        UIStil.stilizujListu(lista);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));

        JTextField novaEkipa = UIStil.stilizujPolje(new JTextField());
        UIStil.Dugme dodaj = UIStil.primarno(Aplikacija.t("+ Dodaj", "+ Add"));
        UIStil.Dugme ukloni = UIStil.opasno(Aplikacija.t("Ukloni", "Remove"));

        JPanel unos = new JPanel(new BorderLayout(8, 0));
        unos.setOpaque(false);
        unos.add(novaEkipa, BorderLayout.CENTER);
        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        dugmad.setOpaque(false);
        dugmad.add(dodaj);
        dugmad.add(ukloni);
        unos.add(dugmad, BorderLayout.EAST);

        UIStil.Kartica ucesniciKartica = new UIStil.Kartica(18);
        ucesniciKartica.setLayout(new BorderLayout(10, 10));
        JLabel ucesniciNaslov = new JLabel(Aplikacija.t("Učesnici (ekipe/igrači)", "Participants (teams/players)"));
        ucesniciNaslov.setFont(ucesniciNaslov.getFont().deriveFont(Font.BOLD, 16f));
        ucesniciNaslov.setForeground(UIStil.tekst());
        ucesniciKartica.add(ucesniciNaslov, BorderLayout.NORTH);
        ucesniciKartica.add(scroll, BorderLayout.CENTER);
        ucesniciKartica.add(unos, BorderLayout.SOUTH);

        Runnable dodajEkipu = () -> {
            String ime = novaEkipa.getText().trim();
            if (ime.isEmpty()) return;
            for (int i = 0; i < ekipeModel.size(); i++) {
                if (ekipeModel.get(i).equalsIgnoreCase(ime)) {
                    Aplikacija.poruka(Aplikacija.t("Taj učesnik već postoji.", "That participant already exists."));
                    return;
                }
            }
            ekipeModel.addElement(ime);
            novaEkipa.setText("");
        };
        dodaj.addActionListener(e -> dodajEkipu.run());
        novaEkipa.addActionListener(e -> dodajEkipu.run());
        ukloni.addActionListener(e -> {
            if (lista.getSelectedIndex() >= 0) ekipeModel.remove(lista.getSelectedIndex());
        });

        UIStil.Dugme kreiraj = UIStil.primarno(Aplikacija.t("Izvuci i napravi raspored", "Draw and create fixtures"));
        kreiraj.setPreferredSize(new Dimension(0, 46));
        kreiraj.addActionListener(e -> {
            String naziv = nazivPolje.getText().trim();
            if (naziv.isEmpty()) {
                Aplikacija.poruka(Aplikacija.t("Upiši naziv turnira.", "Enter a tournament name."));
                return;
            }
            if (ekipeModel.size() < 2) {
                Aplikacija.poruka(Aplikacija.t("Potrebna su najmanje 2 učesnika.", "At least 2 participants are required."));
                return;
            }
            boolean kup = format.getSelectedIndex() == 1;
            Turnir t = new Turnir(naziv, (String) sport.getSelectedItem(), kup, uzvratne.isSelected());
            t.setBodovi((Integer) bPobjeda.getValue(), (Integer) bNerijeseno.getValue(), (Integer) bPoraz.getValue());

            List<String> imena = new ArrayList<>();
            for (int i = 0; i < ekipeModel.size(); i++) imena.add(ekipeModel.get(i));
            if (nasumicno.isSelected()) Collections.shuffle(imena);
            for (String ime : imena) t.dodajEkipu(new Ekipa(ime));

            if (kup) new Kup().pocni(t);
            else new RasporedLige().napraviLigu(t);

            Aplikacija.podaci.getTurniri().add(t);
            Aplikacija.sacuvaj();
            glavni.otvoriTurnir(t);
        });

        JPanel centar = new JPanel(new GridLayout(1, 2, 16, 16));
        centar.setOpaque(false);
        JPanel lijevo = new JPanel(new BorderLayout());
        lijevo.setOpaque(false);
        lijevo.add(formaKartica, BorderLayout.NORTH);
        centar.add(lijevo);
        centar.add(ucesniciKartica);

        add(centar, BorderLayout.CENTER);
        add(kreiraj, BorderLayout.SOUTH);
    }
}