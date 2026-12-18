package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UIStil {

    public static boolean tamna() {
        return Aplikacija.podaci != null && Aplikacija.podaci.isTamna();
    }

    // Dinamičke boje koje prate svijetlu/tamnu temu
    public static Color pozadina() {
        return tamna() ? new Color(24, 28, 32) : new Color(244, 246, 249);
    }

    public static Color kartica() {
        return tamna() ? new Color(36, 41, 46) : Color.WHITE;
    }

    public static Color border() {
        return tamna() ? new Color(56, 62, 70) : new Color(222, 228, 235);
    }

    public static Color tekst() {
        return tamna() ? new Color(235, 240, 245) : new Color(20, 28, 38);
    }

    public static Color tekstSivi() {
        return tamna() ? new Color(155, 165, 175) : new Color(100, 112, 125);
    }

    public static final Color PRIMARNA = new Color(31, 115, 86);       // Sportska zelena
    public static final Color PRIMARNA_HOVER = new Color(24, 92, 68);

    public static final Color OPASNA = new Color(210, 55, 55);         // Crvena za brisanje
    public static final Color OPASNA_HOVER = new Color(175, 40, 40);

    public static Color sekundarna() {
        return tamna() ? new Color(52, 58, 66) : new Color(228, 233, 238);
    }

    public static Color sekundarnaHover() {
        return tamna() ? new Color(68, 76, 86) : new Color(208, 215, 223);
    }

    // Zaobljeno dugme sa hover efektom
    public static class Dugme extends JButton {
        private final Color normal;
        private final Color hover;
        private final int radius;

        public Dugme(String text, Color normal, Color hover, Color fg, int radius) {
            super(text);
            this.normal = normal;
            this.hover = hover;
            this.radius = radius;

            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setForeground(fg);
            setBackground(normal);
            setFont(getFont().deriveFont(Font.BOLD));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(10, 18, 10, 18));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (isEnabled()) {
                        setBackground(hover);
                        repaint();
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    setBackground(normal);
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(isEnabled() ? getBackground() : border());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static Dugme primarno(String text) {
        return new Dugme(text, PRIMARNA, PRIMARNA_HOVER, Color.WHITE, 14);
    }

    public static Dugme sekundarno(String text) {
        return new Dugme(text, sekundarna(), sekundarnaHover(), tekst(), 14);
    }

    public static Dugme opasno(String text) {
        return new Dugme(text, OPASNA, OPASNA_HOVER, Color.WHITE, 14);
    }

    // Zaobljena kartica (panel)
    public static class Kartica extends JPanel {
        private final int radius;

        public Kartica(int radius) {
            this.radius = radius;
            setOpaque(false);
            setBorder(new EmptyBorder(16, 18, 16, 18));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(kartica());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.setColor(border());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static JTextField stilizujPolje(JTextField p) {
        p.setBackground(tamna() ? new Color(48, 54, 60) : Color.WHITE);
        p.setForeground(tekst());
        p.setCaretColor(tekst());
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border(), 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));
        return p;
    }

    public static void stilizujTabelu(JTable tabela) {
        tabela.setRowHeight(34);
        tabela.setShowVerticalLines(false);
        tabela.setGridColor(border());
        tabela.setBackground(kartica());
        tabela.setForeground(tekst());
        tabela.setSelectionBackground(tamna() ? new Color(35, 85, 65) : new Color(216, 243, 228));
        tabela.setSelectionForeground(tekst());
        tabela.setBorder(BorderFactory.createEmptyBorder());

        JTableHeader h = tabela.getTableHeader();
        h.setPreferredSize(new Dimension(h.getWidth(), 38));
        h.setBackground(pozadina());
        h.setForeground(tekstSivi());
        h.setFont(h.getFont().deriveFont(Font.BOLD));
        h.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, border()));

        DefaultTableCellRenderer r = new DefaultTableCellRenderer();
        r.setBorder(new EmptyBorder(0, 10, 0, 10));
        tabela.setDefaultRenderer(Object.class, r);
    }

    public static void stilizujListu(JList<?> lista) {
        lista.setBackground(kartica());
        lista.setForeground(tekst());
        lista.setFixedCellHeight(32);
        lista.setSelectionBackground(tamna() ? new Color(35, 85, 65) : new Color(216, 243, 228));
        lista.setSelectionForeground(tekst());
        lista.setBorder(new EmptyBorder(4, 8, 4, 8));
    }
}