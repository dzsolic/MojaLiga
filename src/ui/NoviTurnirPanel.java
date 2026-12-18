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
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel naslov = new JLabel(Aplikacija.t("Novi turnir", "New tournament"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        add(naslov, BorderLayout.NORTH);

        if (!Aplikacija.organizator()) {
            add(new JLabel(Aplikacija.t("Turnire mogu kreirati samo organizatori.",
                    "Only organizers can create tournaments.")), BorderLayout.CENTER);
            return;
        }

        JTextField nazivPolje = new JTextField();
        JComboBox<String> sport = new JComboBox<>(new String[]{
                "Mali fudbal", "Fudbal", "Košarka", "Stoni tenis", "E-sport (FIFA)"});
        JComboBox<String> format = new JComboBox<>(new String[]{"Liga", "Kup"});
        JCheckBox uzvratne = new JCheckBox(Aplikacija.t("Uzvratne utakmice", "Return legs"));
        JCheckBox nasumicno = new JCheckBox(Aplikacija.t("Nasumično izvlačenje", "Random draw"), true);
        JSpinner bPobjeda = new JSpinner(new SpinnerNumberModel(3, 0, 10, 1));
        JSpinner bNerijeseno = new JSpinner(new SpinnerNumberModel(1, 0, 10, 1));
        JSpinner bPoraz = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

        JPanel forma = new JPanel(new GridLayout(0, 2, 10, 10));
        forma.add(new JLabel(Aplikacija.t("Naziv turnira", "Tournament name")));
        forma.add(nazivPolje);
        forma.add(new JLabel(Aplikacija.t("Sport", "Sport")));
        forma.add(sport);
        forma.add(new JLabel(Aplikacija.t("Format (liga/kup)", "Format (league/cup)")));
        forma.add(format);
        forma.add(new JLabel(Aplikacija.t("Bodovi za pobjedu", "Points for a win")));
        forma.add(bPobjeda);
        forma.add(new JLabel(Aplikacija.t("Bodovi za neriješeno", "Points for a draw")));
        forma.add(bNerijeseno);
        forma.add(new JLabel(Aplikacija.t("Bodovi za poraz", "Points for a loss")));
        forma.add(bPoraz);
        forma.add(uzvratne);
        forma.add(nasumicno);

        // učesnici
        JList<String> lista = new JList<>(ekipeModel);
        JTextField novaEkipa = new JTextField();
        JButton dodaj = new JButton(Aplikacija.t("+ Dodaj", "+ Add"));
        JButton ukloni = new JButton(Aplikacija.t("Ukloni", "Remove"));
        JPanel unos = new JPanel(new BorderLayout(5, 5));
        unos.add(novaEkipa, BorderLayout.CENTER);
        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        dugmad.add(dodaj);
        dugmad.add(ukloni);
        unos.add(dugmad, BorderLayout.EAST);

        JPanel ucesnici = new JPanel(new BorderLayout(5, 5));
        ucesnici.setBorder(BorderFactory.createTitledBorder(Aplikacija.t("Učesnici (ekipe/igrači)",
                "Participants (teams/players)")));
        ucesnici.add(new JScrollPane(lista), BorderLayout.CENTER);
        ucesnici.add(unos, BorderLayout.SOUTH);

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

        JButton kreiraj = new JButton(Aplikacija.t("Izvuci i napravi raspored", "Draw and create fixtures"));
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

        JPanel centar = new JPanel(new GridLayout(1, 2, 20, 10));
        JPanel lijevo = new JPanel(new BorderLayout());
        lijevo.add(forma, BorderLayout.NORTH);
        centar.add(lijevo);
        centar.add(ucesnici);
        add(centar, BorderLayout.CENTER);
        add(kreiraj, BorderLayout.SOUTH);
    }
}
