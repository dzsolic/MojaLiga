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
    // Zelena za tekst: svjetlija u tamnoj temi radi kontrasta
    public static Color akcent() {
        return tamna() ? new Color(94, 214, 160) : PRIMARNA;
    }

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
        private final Color fg;
        private boolean aktivno;
        private boolean meniMod;

        public Dugme(String text, Color normal, Color hover, Color fg, int radius) {
            super(text);
            this.fg = fg;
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

        // Istaknuta (aktivna) stavka, koristi se u bočnom meniju
        public Dugme meni() {
            this.meniMod = true;
            return this;
        }

        public void setAktivno(boolean aktivno) {
            this.aktivno = aktivno;
            setForeground(aktivno ? (meniMod ? Color.WHITE : akcent()) : fg);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color boja = !isEnabled() ? border()
                    : (aktivno ? (meniMod ? new Color(255, 255, 255, 62) : odabir()) : getBackground());
            g2.setColor(boja);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            if (aktivno) {
                g2.setColor(meniMod ? new Color(170, 245, 205) : PRIMARNA);
                g2.fillRoundRect(0, 9, 4, getHeight() - 18, 4, 4);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Stavka bočnog menija (na zelenoj pozadini): providna, bijeli tekst
    public static Dugme meniStavka(String text) {
        return new Dugme(text, new Color(0, 0, 0, 0), new Color(255, 255, 255, 38), Color.WHITE, 14).meni();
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
            int w = getWidth() - 4, h = getHeight() - 4;
            if (!tamna()) {   // meka sjena ispod kartice
                g2.setColor(new Color(10, 40, 30, 9));
                g2.fillRoundRect(0, 4, w + 3, h, radius, radius);
                g2.setColor(new Color(10, 40, 30, 13));
                g2.fillRoundRect(1, 3, w + 1, h, radius, radius);
                g2.setColor(new Color(10, 40, 30, 17));
                g2.fillRoundRect(1, 2, w, h, radius, radius);
            }
            g2.setColor(kartica());
            g2.fillRoundRect(0, 0, w, h, radius, radius);
            g2.setColor(border());
            g2.drawRoundRect(0, 0, w, h, radius, radius);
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

    // Boja reda u tabeli (naizmjenično, ili odabrani red)
    public static Color redBoja(boolean odabran, int red) {
        if (odabran) return odabir();
        return red % 2 == 0 ? kartica() : (tamna() ? new Color(31, 36, 41) : new Color(248, 250, 252));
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

        tabela.setFillsViewportHeight(true);

        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(SwingConstants.LEFT);
            }

            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, false, false, row, col);
                setBackground(pozadina());
                setForeground(tekstSivi());
                setFont(getFont().deriveFont(Font.BOLD));
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, border()),
                        new EmptyBorder(0, 10, 0, 10)));
                return this;
            }
        });

        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            {
                setBorder(new EmptyBorder(0, 10, 0, 10));
            }

            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, false, row, col);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                if (!sel) {
                    setBackground(row % 2 == 0 ? kartica()
                            : (tamna() ? new Color(31, 36, 41) : new Color(248, 250, 252)));
                }
                setForeground(tekst());
                return this;
            }
        });
    }

    public static void stilizujListu(JList<?> lista) {
        lista.setBackground(kartica());
        lista.setForeground(tekst());
        lista.setFixedCellHeight(32);
        lista.setSelectionBackground(tamna() ? new Color(35, 85, 65) : new Color(216, 243, 228));
        lista.setSelectionForeground(tekst());
        lista.setBorder(new EmptyBorder(4, 8, 4, 8));
    }

    // ===================== Dodatni stilovi =====================

    private static Color polje() {
        return tamna() ? new Color(48, 54, 60) : Color.WHITE;
    }

    private static Color odabir() {
        return tamna() ? new Color(35, 85, 65) : new Color(216, 243, 228);
    }

    private static Graphics2D glatko(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    private static void strelica(Graphics2D g2, int cx, int cy, boolean gore, Color boja) {
        g2.setColor(boja);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int a = gore ? 2 : -2;
        g2.drawPolyline(new int[]{cx - 4, cx, cx + 4}, new int[]{cy + a, cy - a, cy + a}, 3);
    }

    private static JButton prazno() {
        JButton b = new JButton();
        b.setPreferredSize(new Dimension(0, 0));
        b.setMinimumSize(new Dimension(0, 0));
        b.setMaximumSize(new Dimension(0, 0));
        return b;
    }

    private static JButton ravnoDugme(Dimension velicina, boolean gore) {
        JButton b = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = glatko(g);
                strelica(g2, getWidth() / 2, getHeight() / 2, gore, tekstSivi());
                g2.dispose();
            }
        };
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setOpaque(false);
        b.setBorder(null);
        b.setPreferredSize(velicina);
        return b;
    }

    // --- padajući izbornik ---
    public static <T> void stilizujCombo(JComboBox<T> c) {
        c.setUI(new ComboUI());
        c.setBackground(polje());
        c.setForeground(tekst());
        c.setOpaque(false);
        c.setBorder(new EmptyBorder(2, 2, 2, 2));
        c.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i,
                                                          boolean sel, boolean foc) {
                super.getListCellRendererComponent(l, v, i, sel, false);
                setOpaque(i >= 0);
                setBorder(new EmptyBorder(6, 10, 6, 10));
                setBackground(sel ? odabir() : polje());
                setForeground(tekst());
                return this;
            }
        });
        try {
            Object popup = c.getAccessibleContext().getAccessibleChild(0);
            if (popup instanceof JComponent) {
                ((JComponent) popup).setBorder(BorderFactory.createLineBorder(border(), 1));
            }
        } catch (Exception ignored) {
        }
        Dimension d = c.getPreferredSize();
        c.setPreferredSize(new Dimension(d.width + 8, Math.max(d.height, 38)));
    }

    private static class ComboUI extends javax.swing.plaf.basic.BasicComboBoxUI {
        @Override
        protected JButton createArrowButton() {
            return ravnoDugme(new Dimension(28, 28), false);
        }

        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = glatko(g);
            g2.setColor(polje());
            g2.fillRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 12, 12);
            g2.dispose();
            super.paint(g, c);
            g2 = glatko(g);
            g2.setColor(border());
            g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 12, 12);
            g2.dispose();
        }
    }

    // --- brojač (spinner) ---
    public static void stilizujSpinner(JSpinner s) {
        s.setUI(new SpinnerUI());
        s.setBackground(polje());
        s.setBorder(BorderFactory.createLineBorder(border(), 1, true));
        JComponent ed = s.getEditor();
        ed.setBorder(null);
        ed.setBackground(polje());
        if (ed instanceof JSpinner.DefaultEditor) {
            JFormattedTextField tf = ((JSpinner.DefaultEditor) ed).getTextField();
            tf.setBackground(polje());
            tf.setForeground(tekst());
            tf.setCaretColor(tekst());
            tf.setBorder(new EmptyBorder(6, 8, 6, 4));
            tf.setHorizontalAlignment(SwingConstants.CENTER);
        }
        Dimension d = s.getPreferredSize();
        s.setPreferredSize(new Dimension(Math.max(d.width, 78), Math.max(d.height, 38)));
    }

    private static class SpinnerUI extends javax.swing.plaf.basic.BasicSpinnerUI {
        @Override
        protected Component createNextButton() {
            JButton b = ravnoDugme(new Dimension(24, 16), true);
            b.setName("Spinner.nextButton");
            installNextButtonListeners(b);
            return b;
        }

        @Override
        protected Component createPreviousButton() {
            JButton b = ravnoDugme(new Dimension(24, 16), false);
            b.setName("Spinner.previousButton");
            installPreviousButtonListeners(b);
            return b;
        }
    }

    // --- potvrdni okvir ---
    public static void stilizujCheck(JCheckBox c) {
        c.setOpaque(false);
        c.setForeground(tekst());
        c.setFocusPainted(false);
        c.setIconTextGap(10);
        c.setCursor(new Cursor(Cursor.HAND_CURSOR));
        c.setIcon(new Icon() {
            @Override
            public void paintIcon(Component comp, Graphics g, int x, int y) {
                AbstractButton b = (AbstractButton) comp;
                Graphics2D g2 = glatko(g);
                if (b.isSelected()) {
                    g2.setColor(b.isEnabled() ? PRIMARNA : border());
                    g2.fillRoundRect(x, y, 19, 19, 7, 7);
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawPolyline(new int[]{x + 5, x + 9, x + 14}, new int[]{y + 10, y + 14, y + 6}, 3);
                } else {
                    g2.setColor(polje());
                    g2.fillRoundRect(x, y, 19, 19, 7, 7);
                    g2.setColor(tekstSivi());
                    g2.drawRoundRect(x, y, 19, 19, 7, 7);
                }
                g2.dispose();
            }

            @Override
            public int getIconWidth() { return 20; }

            @Override
            public int getIconHeight() { return 20; }
        });
    }

    // --- scroll i klizači ---
    public static void stilizujScroll(JScrollPane s) {
        s.setBorder(BorderFactory.createLineBorder(border(), 1, true));
        s.getViewport().setBackground(kartica());
        s.setBackground(kartica());
        if (s.getColumnHeader() != null) s.getColumnHeader().setBackground(pozadina());
        s.getVerticalScrollBar().setUI(new TankiScroll());
        s.getVerticalScrollBar().setPreferredSize(new Dimension(11, 0));
        s.getVerticalScrollBar().setUnitIncrement(16);
        s.getHorizontalScrollBar().setUI(new TankiScroll());
        s.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 11));
        if (Boolean.TRUE.equals(s.getClientProperty("prozirno"))) {
            s.setBorder(null);
            s.getViewport().setBackground(pozadina());
            s.setBackground(pozadina());
            s.getVerticalScrollBar().setBackground(pozadina());
            s.getHorizontalScrollBar().setBackground(pozadina());
        }
    }

    private static class TankiScroll extends javax.swing.plaf.basic.BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = tamna() ? new Color(90, 98, 108) : new Color(188, 197, 208);
            trackColor = kartica();
        }

        @Override
        protected JButton createDecreaseButton(int orientation) { return prazno(); }

        @Override
        protected JButton createIncreaseButton(int orientation) { return prazno(); }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(trackColor);
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            if (r.isEmpty() || !scrollbar.isEnabled()) return;
            Graphics2D g2 = glatko(g);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 8, 8);
            g2.dispose();
        }
    }

    // --- tabovi u obliku "pilule" ---
    public static void stilizujTabove(JTabbedPane t) {
        t.setUI(new PiluleTabovi());
        t.setOpaque(false);
        t.setFont(t.getFont().deriveFont(Font.BOLD));
    }

    private static class PiluleTabovi extends javax.swing.plaf.basic.BasicTabbedPaneUI {
        @Override
        protected void installDefaults() {
            super.installDefaults();
            tabInsets = new Insets(8, 20, 8, 20);
            selectedTabPadInsets = new Insets(0, 0, 0, 0);
            tabAreaInsets = new Insets(0, 0, 12, 0);
            contentBorderInsets = new Insets(0, 0, 0, 0);
        }

        @Override
        protected void paintTabBackground(Graphics g, int p, int i, int x, int y, int w, int h, boolean sel) {
            Graphics2D g2 = glatko(g);
            g2.setColor(sel ? PRIMARNA : sekundarna());
            g2.fillRoundRect(x + 2, y + 1, w - 4, h - 2, 16, 16);
            g2.dispose();
        }

        @Override
        protected void paintTabBorder(Graphics g, int p, int i, int x, int y, int w, int h, boolean sel) {
        }

        @Override
        protected void paintContentBorder(Graphics g, int p, int sel) {
        }

        @Override
        protected void paintFocusIndicator(Graphics g, int p, Rectangle[] rects, int i,
                                           Rectangle icon, Rectangle text, boolean sel) {
        }

        @Override
        protected void paintText(Graphics g, int p, Font font, FontMetrics m, int i,
                                 String title, Rectangle textRect, boolean sel) {
            g.setFont(font);
            g.setColor(sel ? Color.WHITE : tekst());
            g.drawString(title, textRect.x, textRect.y + m.getAscent());
        }
    }

    // --- traka napretka ---
    public static void stilizujProgres(JProgressBar p) {
        p.setUI(new ProgresUI());
        p.setBorderPainted(false);
        p.setOpaque(false);
        p.setPreferredSize(new Dimension(0, 10));
    }

    private static class ProgresUI extends javax.swing.plaf.basic.BasicProgressBarUI {
        @Override
        protected void paintDeterminate(Graphics g, JComponent c) {
            Insets b = progressBar.getInsets();
            int w = progressBar.getWidth() - b.left - b.right;
            int h = progressBar.getHeight() - b.top - b.bottom;
            int pun = getAmountFull(b, w, h);
            Graphics2D g2 = glatko(g);
            Color[] boje = (Color[]) progressBar.getClientProperty("boje");
            g2.setColor(boje != null ? boje[0] : border());
            g2.fillRoundRect(b.left, b.top, w, h, h, h);
            g2.setColor(boje != null ? boje[1] : PRIMARNA);
            g2.fillRoundRect(b.left, b.top, pun, h, h, h);
            g2.dispose();
        }
    }

    // --- višelinijsko polje ---
    public static void stilizujTekst(JTextArea t) {
        t.setBackground(polje());
        t.setForeground(tekst());
        t.setCaretColor(tekst());
        t.setBorder(new EmptyBorder(8, 12, 8, 12));
        t.setLineWrap(true);
        t.setWrapStyleWord(true);
    }

    // Prolazi kroz cijeli panel i stilizuje sve kontrole koje još nisu stilizovane
    public static void stilizujSve(Container korijen) {
        for (Component k : korijen.getComponents()) {
            if (k instanceof JComboBox) {
                stilizujCombo((JComboBox<?>) k);
            } else if (k instanceof JSpinner) {
                stilizujSpinner((JSpinner) k);
            } else if (k instanceof JCheckBox) {
                stilizujCheck((JCheckBox) k);
            } else if (k instanceof JProgressBar) {
                stilizujProgres((JProgressBar) k);
            } else if (k instanceof JSlider) {
                ((JSlider) k).setOpaque(false);
            } else if (k instanceof JScrollPane) {
                JScrollPane sp = (JScrollPane) k;
                stilizujScroll(sp);
                Component v = sp.getViewport().getView();
                if (v instanceof JTextArea) stilizujTekst((JTextArea) v);
            } else if (k instanceof JTabbedPane) {
                stilizujTabove((JTabbedPane) k);
                stilizujSve((Container) k);
            } else if (k instanceof JButton || k instanceof JTextField) {
                // već stilizovano
            } else if (k instanceof Container) {
                stilizujSve((Container) k);
            }
        }
    }
}
