package ui;

import javax.swing.*;
import java.awt.*;

public class SplashEkran extends JWindow {

    public SplashEkran() {
        setBackground(new Color(0, 0, 0, 0));

        UIStil.Kartica p = new UIStil.Kartica(24);
        p.setLayout(new BorderLayout(14, 14));
        p.setBorder(BorderFactory.createEmptyBorder(30, 40, 28, 40));

        JLabel logo = new JLabel(new ImageIcon(Aplikacija.ikona()), SwingConstants.CENTER);
        JLabel naslov = new JLabel("MojaLiga", SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 36f));
        naslov.setForeground(UIStil.tekst());

        JLabel podnaslov = new JLabel(Aplikacija.t("Napravi turnir za svoju raju",
                "Run a tournament for your friends"), SwingConstants.CENTER);
        podnaslov.setForeground(UIStil.tekstSivi());

        JProgressBar traka = new JProgressBar(0, 100);
        traka.setPreferredSize(new Dimension(0, 8));
        traka.setForeground(UIStil.PRIMARNA);
        traka.setBackground(UIStil.border());
        traka.setBorderPainted(false);

        JPanel sredina = new JPanel(new GridLayout(0, 1, 6, 6));
        sredina.setOpaque(false);
        sredina.add(logo);
        sredina.add(naslov);
        sredina.add(podnaslov);

        p.add(sredina, BorderLayout.CENTER);
        p.add(traka, BorderLayout.SOUTH);

        setContentPane(p);
        setSize(460, 340);
        setLocationRelativeTo(null);

        Timer timer = new Timer(25, null);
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