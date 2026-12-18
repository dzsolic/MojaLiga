package ui;

import javax.swing.*;
import java.awt.*;

public class SplashEkran extends JWindow {

    public SplashEkran() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(31, 78, 61), 3),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)));

        JLabel logo = new JLabel(new ImageIcon(Aplikacija.ikona()), SwingConstants.CENTER);
        JLabel naslov = new JLabel("MojaLiga", SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 36f));
        JLabel podnaslov = new JLabel(Aplikacija.t("Napravi turnir za svoju raju",
                "Run a tournament for your friends"), SwingConstants.CENTER);
        JProgressBar traka = new JProgressBar(0, 100);

        JPanel sredina = new JPanel(new GridLayout(0, 1, 5, 5));
        sredina.add(logo);
        sredina.add(naslov);
        sredina.add(podnaslov);
        p.add(sredina, BorderLayout.CENTER);
        p.add(traka, BorderLayout.SOUTH);

        setContentPane(p);
        setSize(460, 360);
        setLocationRelativeTo(null);

        Timer timer = new Timer(30, null);
        timer.addActionListener(e -> {
            traka.setValue(traka.getValue() + 2);
            if (traka.getValue() >= 100) {
                timer.stop();
                dispose();
                new WelcomeEkran().setVisible(true);
            }
        });
        timer.start();
    }
}
