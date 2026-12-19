package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// Grafički prikaz kupa: kolone po kolima, svaki par je kartica, na kraju pehar
public class KupPanel extends JPanel {
    private final Turnir turnir;
    private final JPanel sadrzaj = new JPanel();

    public KupPanel(Turnir turnir) {
        this.turnir = turnir;
        setLayout(new BorderLayout());
        setOpaque(false);

        sadrzaj.setOpaque(false);
        sadrzaj.setLayout(new BoxLayout(sadrzaj, BoxLayout.X_AXIS));
        sadrzaj.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JScrollPane scroll = new JScrollPane(sadrzaj);
        scroll.putClientProperty("prozirno", Boolean.TRUE);
        add(scroll, BorderLayout.CENTER);
        osvjezi();
    }

    public void osvjezi() {
        sadrzaj.removeAll();
        List<KupKolo> kola = turnir.getKupKola();
        for (int i = 0; i < kola.size(); i++) {
            sadrzaj.add(kolona(kola.get(i)));
            if (i < kola.size() - 1) sadrzaj.add(strelica());
        }
        Ekipa pobjednik = Aplikacija.pobjednik(turnir);
        if (pobjednik != null) {
            sadrzaj.add(strelica());
            sadrzaj.add(prvak(pobjednik));
        }
        sadrzaj.revalidate();
        sadrzaj.repaint();
    }

    private String imeKola(KupKolo k) {
        int n = k.getParovi().size();
        if (k.getSlobodna() == null) {
            if (n == 1) return Aplikacija.t("Finale", "Final");
            if (n == 2) return Aplikacija.t("Polufinale", "Semi-final");
            if (n == 4) return Aplikacija.t("Četvrtfinale", "Quarter-final");
        }
        return Aplikacija.t("Kolo ", "Round ") + k.getBroj();
    }

    private JPanel kolona(KupKolo k) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setAlignmentY(Component.CENTER_ALIGNMENT);

        JLabel naslov = new JLabel(imeKola(k), SwingConstants.CENTER);
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 14f));
        naslov.setForeground(UIStil.tekstSivi());
        naslov.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.add(naslov);
        p.add(Box.createVerticalStrut(12));

        for (KupPar par : k.getParovi()) {
            JPanel kartica = parKartica(par);
            kartica.setAlignmentX(Component.CENTER_ALIGNMENT);
            p.add(kartica);
            p.add(Box.createVerticalStrut(14));
        }
        if (k.getSlobodna() != null) {
            UIStil.Kartica s = new UIStil.Kartica(14);
            s.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
            s.setLayout(new GridLayout(0, 1, 0, 2));
            JLabel ime = new JLabel(k.getSlobodna().toString());
            ime.setFont(ime.getFont().deriveFont(Font.BOLD));
            ime.setForeground(UIStil.akcent());
            JLabel opis = new JLabel(Aplikacija.t("slobodan prolaz", "bye"));
            opis.setForeground(UIStil.tekstSivi());
            s.add(ime);
            s.add(opis);
            fiksiraj(s, 210, 62);
            s.setAlignmentX(Component.CENTER_ALIGNMENT);
            p.add(s);
        }
        return p;
    }

    private void fiksiraj(JComponent c, int w, int h) {
        Dimension d = new Dimension(w, h);
        c.setPreferredSize(d);
        c.setMinimumSize(d);
        c.setMaximumSize(d);
    }

    private JPanel parKartica(KupPar par) {
        UIStil.Kartica k = new UIStil.Kartica(14);
        k.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        k.setLayout(new GridLayout(0, 1, 0, 4));
        k.add(red(par, par.getEkipa1(), par.getGolovi1()));
        k.add(red(par, par.getEkipa2(), par.getGolovi2()));
        fiksiraj(k, 210, 82);
        return k;
    }

    private JPanel red(KupPar par, Ekipa e, int golovi) {
        boolean pobjednik = par.getPobjednik() == e;
        JLabel ime = new JLabel(e.toString());
        ime.setFont(ime.getFont().deriveFont(pobjednik ? Font.BOLD : Font.PLAIN));
        ime.setForeground(pobjednik ? UIStil.akcent() : UIStil.tekst());

        String g = par.sveOdigrano() ? String.valueOf(golovi) : "-";
        if (par.sveOdigrano() && par.getGolovi1() == par.getGolovi2() && par.getPobjednikPenala() == e) {
            g += " (p)";
        }
        JLabel gol = new JLabel(g);
        gol.setFont(gol.getFont().deriveFont(Font.BOLD));
        gol.setForeground(pobjednik ? UIStil.akcent() : UIStil.tekstSivi());

        JPanel red = new JPanel(new BorderLayout());
        red.setOpaque(false);
        red.add(ime, BorderLayout.CENTER);
        red.add(gol, BorderLayout.EAST);
        return red;
    }

    private JComponent strelica() {
        JLabel l = new JLabel("›");
        l.setFont(l.getFont().deriveFont(Font.BOLD, 38f));
        l.setForeground(UIStil.border());
        l.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        l.setAlignmentY(Component.CENTER_ALIGNMENT);
        return l;
    }

    private JPanel prvak(Ekipa pobjednik) {
        UIUkras.Gradijent p = new UIUkras.Gradijent(20);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        p.setAlignmentY(Component.CENTER_ALIGNMENT);

        UIUkras.Ilustracija pehar = new UIUkras.Ilustracija(0, 80, false);
        pehar.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel naslov = new JLabel(Aplikacija.t("POBJEDNIK", "WINNER"));
        naslov.setForeground(new Color(255, 220, 120));
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 12f));
        naslov.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel ime = new JLabel(pobjednik.toString());
        ime.setForeground(Color.WHITE);
        ime.setFont(ime.getFont().deriveFont(Font.BOLD, 20f));
        ime.setAlignmentX(Component.CENTER_ALIGNMENT);

        p.add(pehar);
        p.add(Box.createVerticalStrut(4));
        p.add(naslov);
        p.add(ime);
        fiksiraj(p, 190, 170);
        return p;
    }
}
