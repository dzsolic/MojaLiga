package ui;

import javax.swing.*;
import java.awt.*;

public class OAplikaciji extends JPanel {

    public OAplikaciji() {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JLabel naslov = new JLabel(Aplikacija.t("O aplikaciji", "About"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        naslov.setForeground(UIStil.tekst());
        add(naslov, BorderLayout.NORTH);

        UIStil.Kartica kartica = new UIStil.Kartica(18);
        kartica.setLayout(new FlowLayout(FlowLayout.LEFT, 24, 16));

        JLabel logo = new JLabel(new ImageIcon(Aplikacija.ikona()));
        JLabel tekst = new JLabel("<html><h2 style='margin-top:0;'>MojaLiga 1.0</h2>"
                + "<p>" + Aplikacija.t(
                "Desktop aplikacija za organizaciju rekreativnih liga i kup turnira.<br>"
                        + "Raspored, nasumično izvlačenje, tabela i lista strijelaca.",
                "Desktop application for organizing recreational leagues and cup tournaments.<br>"
                        + "Fixtures, random draw, table and top scorers.") + "</p><br>"
                + "<p>Politehnički fakultet u Zenici<br>"
                + Aplikacija.t("Predmet: Metode razvoja softvera", "Course: Software Development Methods") + "<br>"
                + Aplikacija.t("Tim: ", "Team: ") + "Ajdin Fazlihodžić, Džejlan Solić</p></html>");
        tekst.setForeground(UIStil.tekst());

        kartica.add(logo);
        kartica.add(tekst);

        JPanel omot = new JPanel(new BorderLayout());
        omot.setOpaque(false);
        omot.add(kartica, BorderLayout.NORTH);
        add(omot, BorderLayout.CENTER);
    }
}