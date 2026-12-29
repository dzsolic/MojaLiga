package ui;

import javax.swing.*;
import java.awt.*;

public class SplashEkran extends JWindow {

    public SplashEkran() {
        setBackground(new Color(0, 0, 0, 0));

        UIUkras.Gradijent p = new UIUkras.Gradijent(26);
        p.setLayout(new BorderLayout(14, 14));
        p.setBorder(BorderFactory.createEmptyBorder(30, 40, 28, 40));

        JLabel logo = new JLabel(Logo.slika(120, Color.WHITE), SwingConstants.CENTER);
        JLabel naslov = new JLabel("MojaLiga", SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 36f));
        naslov.setForeground(Color.WHITE);

        JLabel podnaslov = new JLabel(Aplikacija.t("Napravi turnir za svoju raju",
                "Run a tournament for your friends"), SwingConstants.CENTER);
        podnaslov.setForeground(new Color(205, 232, 219));

        JProgressBar traka = new JProgressBar(0, 100);
        traka.setPreferredSize(new Dimension(0, 8));
        traka.putClientProperty("boje", new Color[]{new Color(255, 255, 255, 60), Color.WHITE});
        traka.setBackground(UIStil.border());
        traka.setBorderPainted(false);

        JPanel sredina = new JPanel(new GridLayout(0, 1, 6, 6));
        sredina.setOpaque(false);
        sredina.add(naslov);
        sredina.add(podnaslov);

        JPanel dno = new JPanel(new BorderLayout(0, 18));
        dno.setOpaque(false);
        dno.add(sredina, BorderLayout.CENTER);
        dno.add(traka, BorderLayout.SOUTH);

        p.add(logo, BorderLayout.CENTER);
        p.add(dno, BorderLayout.SOUTH);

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

    @Override
    public void setVisible(boolean b) {
        if (b) UIStil.stilizujSve(getContentPane());
        super.setVisible(b);
    }
}
