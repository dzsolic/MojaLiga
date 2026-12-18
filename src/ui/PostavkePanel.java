package ui;

import model.Podaci;

import javax.swing.*;
import java.awt.*;

public class PostavkePanel extends JPanel {

    public PostavkePanel(GlavniProzor glavni) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        Podaci p = Aplikacija.podaci;

        JLabel naslov = new JLabel(Aplikacija.t("Postavke", "Settings"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        add(naslov, BorderLayout.NORTH);

        JComboBox<String> jezik = new JComboBox<>(new String[]{"Bosanski", "English"});
        jezik.setSelectedIndex("en".equals(p.getJezik()) ? 1 : 0);
        JComboBox<String> tema = new JComboBox<>(new String[]{
                Aplikacija.t("Svijetla", "Light"), Aplikacija.t("Tamna", "Dark")});
        tema.setSelectedIndex(p.isTamna() ? 1 : 0);
        JSlider velicina = new JSlider(11, 24, p.getVelicinaTeksta());
        velicina.setMajorTickSpacing(3);
        velicina.setPaintTicks(true);
        velicina.setPaintLabels(true);
        JButton primijeni = new JButton(Aplikacija.t("Primijeni", "Apply"));

        JPanel forma = new JPanel(new GridLayout(0, 2, 10, 15));
        forma.add(new JLabel(Aplikacija.t("Jezik", "Language")));
        forma.add(jezik);
        forma.add(new JLabel(Aplikacija.t("Boja teme", "Theme")));
        forma.add(tema);
        forma.add(new JLabel(Aplikacija.t("Veličina teksta (pristupačnost)", "Text size (accessibility)")));
        forma.add(velicina);
        forma.add(new JLabel(""));
        forma.add(primijeni);

        primijeni.addActionListener(e -> {
            p.setJezik(jezik.getSelectedIndex() == 1 ? "en" : "bs");
            p.setTamna(tema.getSelectedIndex() == 1);
            p.setVelicinaTeksta(velicina.getValue());
            Aplikacija.sacuvaj();
            Aplikacija.primijeniTemu();
            glavni.dispose();
            new GlavniProzor().setVisible(true);
        });

        JPanel omot = new JPanel(new BorderLayout());
        omot.add(forma, BorderLayout.NORTH);
        add(omot, BorderLayout.CENTER);
    }
}
