package ui;

import javax.swing.*;
import java.awt.*;

public class OAplikaciji extends JPanel {

    public OAplikaciji() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel naslov = new JLabel(Aplikacija.t("O aplikaciji", "About"));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 24f));
        add(naslov, BorderLayout.NORTH);

        JLabel logo = new JLabel(new ImageIcon(Aplikacija.ikona()));
        JLabel tekst = new JLabel("<html><h2>MojaLiga 1.0</h2>"
                + "<p>" + Aplikacija.t(
                "Desktop aplikacija za organizaciju rekreativnih liga i kup turnira.<br>"
                        + "Raspored, nasumično izvlačenje, tabela i lista strijelaca.",
                "Desktop application for organizing recreational leagues and cup tournaments.<br>"
                        + "Fixtures, random draw, table and top scorers.") + "</p>"
                + "<p>Politehnički fakultet u Zenici<br>"
                + Aplikacija.t("Predmet: Metode razvoja softvera", "Course: Software Development Methods") + "<br>"
                + Aplikacija.t("Tim: ", "Team: ") + "Ajdin Fazlihodžić, Džejlan Solić</p></html>");

        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        p.add(logo);
        p.add(tekst);
        add(p, BorderLayout.CENTER);
    }
}
