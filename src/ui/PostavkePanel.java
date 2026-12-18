package ui;

import model.Podaci;

import javax.swing.*;
import java.awt.*;

public class PostavkePanel extends JPanel {

    public PostavkePanel(GlavniProzor glavni) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        Podaci p = Aplikacija.podaci;

        JLabel naslov = new JLabel(Aplikacija.t("Postavke", "Settings"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());
        add(naslov, BorderLayout.NORTH);

        JComboBox<String> jezik = new JComboBox<>(new String[]{"Bosanski", "English"});
        jezik.setSelectedIndex("en".equals(p.getJezik()) ? 1 : 0);
        JComboBox<String> tema = new JComboBox<>(new String[]{
                Aplikacija.t("Svijetla", "Light"), Aplikacija.t("Tamna", "Dark")});
        tema.setSelectedIndex(p.isTamna() ? 1 : 0);

        JSlider velicina = new JSlider(11, 24, p.getVelicinaTeksta());
        velicina.setOpaque(false);
        velicina.setMajorTickSpacing(3);
        velicina.setPaintTicks(true);
        velicina.setPaintLabels(true);

        UIStil.Dugme primijeni = UIStil.primarno(Aplikacija.t("Primijeni", "Apply"));

        UIStil.Kartica forma = new UIStil.Kartica(18);
        forma.setLayout(new GridLayout(0, 2, 12, 18));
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
        omot.setOpaque(false);
        omot.add(forma, BorderLayout.NORTH);
        add(omot, BorderLayout.CENTER);
    }
}