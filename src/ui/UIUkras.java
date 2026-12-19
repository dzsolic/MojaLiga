package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.geom.*;

// Ukrasi: gradijenti, nacrtane ikone, animirana lopta i posebni prikazi za tabelu
public class UIUkras {

    public static Color gore() {
        return UIStil.tamna() ? new Color(24, 78, 62) : new Color(38, 134, 100);
    }

    public static Color dolje() {
        return UIStil.tamna() ? new Color(12, 38, 32) : new Color(15, 62, 47);
    }

    private static Graphics2D glatko(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    // ---------- Panel sa zelenim gradijentom i linijama terena ----------
    public static class Gradijent extends JPanel {
        private final int radius;

        public Gradijent(int radius) {
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = glatko(g);
            int w = getWidth(), h = getHeight();
            Shape oblik = radius > 0
                    ? new RoundRectangle2D.Float(0, 0, w, h, radius, radius)
                    : new Rectangle2D.Float(0, 0, w, h);
            g2.setPaint(new GradientPaint(0, 0, gore(), w * 0.5f, h, dolje()));
            g2.fill(oblik);
            g2.setClip(oblik);
            // diskretne linije terena
            g2.setColor(new Color(255, 255, 255, 20));
            g2.setStroke(new BasicStroke(2f));
            int d = (int) (Math.min(w, h) * 1.25);
            g2.drawOval(w - d * 2 / 3, h / 2 - d / 2, d, d);
            g2.drawLine(w - d / 6, 0, w - d / 6, h);
            g2.fillOval(w - d / 6 - 5, h / 2 - 5, 10, 10);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ---------- Nacrtane ikone ----------
    // tip: 0 pehar, 1 lopta, 2 ljudi, 3 izvlačenje, 4 grafikon
    public static void ikona(Graphics2D g, int tip, double cx, double cy, double s, Color fg, Color bg) {
        g = (Graphics2D) g.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(fg);
        float deb = (float) (s * 0.075);
        g.setStroke(new BasicStroke(deb, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        switch (tip) {
            case 0: { // pehar
                Path2D tijelo = new Path2D.Double();
                tijelo.moveTo(cx - 0.30 * s, cy - 0.36 * s);
                tijelo.lineTo(cx + 0.30 * s, cy - 0.36 * s);
                tijelo.curveTo(cx + 0.30 * s, cy + 0.02 * s, cx + 0.16 * s, cy + 0.14 * s, cx, cy + 0.14 * s);
                tijelo.curveTo(cx - 0.16 * s, cy + 0.14 * s, cx - 0.30 * s, cy + 0.02 * s, cx - 0.30 * s, cy - 0.36 * s);
                tijelo.closePath();
                g.fill(tijelo);
                g.draw(new Arc2D.Double(cx - 0.48 * s, cy - 0.32 * s, 0.34 * s, 0.30 * s, 90, 180, Arc2D.OPEN));
                g.draw(new Arc2D.Double(cx + 0.14 * s, cy - 0.32 * s, 0.34 * s, 0.30 * s, -90, 180, Arc2D.OPEN));
                g.fill(new Rectangle2D.Double(cx - 0.04 * s, cy + 0.12 * s, 0.08 * s, 0.17 * s));
                g.fill(new RoundRectangle2D.Double(cx - 0.20 * s, cy + 0.28 * s, 0.40 * s, 0.09 * s, 6, 6));
                break;
            }
            case 1: { // lopta
                double r = 0.42 * s;
                g.fill(new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r));
                g.setClip(new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r));
                g.setColor(bg);
                g.fill(petougao(cx, cy, 0.17 * s, -Math.PI / 2));
                g.setStroke(new BasicStroke(deb * 0.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                for (int i = 0; i < 5; i++) {
                    double a = -Math.PI / 2 + i * 2 * Math.PI / 5;
                    double ux = Math.cos(a), uy = Math.sin(a);
                    g.draw(new Line2D.Double(cx + ux * 0.17 * s, cy + uy * 0.17 * s, cx + ux * 0.30 * s, cy + uy * 0.30 * s));
                    g.fill(petougao(cx + ux * 0.46 * s, cy + uy * 0.46 * s, 0.15 * s, a + Math.PI));
                }
                break;
            }
            case 2: { // ljudi
                g.fill(new Ellipse2D.Double(cx - 0.30 * s, cy - 0.30 * s, 0.26 * s, 0.26 * s));
                g.fill(new Arc2D.Double(cx - 0.38 * s, cy + 0.02 * s, 0.42 * s, 0.42 * s, 0, 180, Arc2D.CHORD));
                g.fill(new Ellipse2D.Double(cx + 0.04 * s, cy - 0.22 * s, 0.26 * s, 0.26 * s));
                g.fill(new Arc2D.Double(cx - 0.04 * s, cy + 0.10 * s, 0.42 * s, 0.42 * s, 0, 180, Arc2D.CHORD));
                break;
            }
            case 3: { // izvlačenje (dvije ukrštene strelice)
                g.draw(new CubicCurve2D.Double(cx - 0.38 * s, cy - 0.20 * s, cx - 0.02 * s, cy - 0.20 * s,
                        cx - 0.02 * s, cy + 0.20 * s, cx + 0.26 * s, cy + 0.20 * s));
                g.fill(trougao(cx + 0.38 * s, cy + 0.20 * s, 0.14 * s, 0));
                g.draw(new CubicCurve2D.Double(cx - 0.38 * s, cy + 0.20 * s, cx - 0.02 * s, cy + 0.20 * s,
                        cx - 0.02 * s, cy - 0.20 * s, cx + 0.26 * s, cy - 0.20 * s));
                g.fill(trougao(cx + 0.38 * s, cy - 0.20 * s, 0.14 * s, 0));
                break;
            }
            default: { // grafikon
                g.fill(new RoundRectangle2D.Double(cx - 0.34 * s, cy - 0.02 * s, 0.17 * s, 0.38 * s, 5, 5));
                g.fill(new RoundRectangle2D.Double(cx - 0.085 * s, cy - 0.20 * s, 0.17 * s, 0.56 * s, 5, 5));
                g.fill(new RoundRectangle2D.Double(cx + 0.17 * s, cy - 0.38 * s, 0.17 * s, 0.74 * s, 5, 5));
            }
        }
        g.dispose();
    }

    private static Path2D petougao(double cx, double cy, double r, double pocetak) {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < 5; i++) {
            double a = pocetak + i * 2 * Math.PI / 5;
            double x = cx + Math.cos(a) * r, y = cy + Math.sin(a) * r;
            if (i == 0) p.moveTo(x, y);
            else p.lineTo(x, y);
        }
        p.closePath();
        return p;
    }

    // trougao koji "gleda" udesno, vrh u (x, y)
    private static Path2D trougao(double x, double y, double v, double ugao) {
        Path2D p = new Path2D.Double();
        p.moveTo(x, y);
        p.lineTo(x - v, y - v * 0.7);
        p.lineTo(x - v, y + v * 0.7);
        p.closePath();
        return p;
    }

    // ---------- Velika ilustracija (opciono animirana lopta) ----------
    public static class Ilustracija extends JComponent {
        private final int tip;
        private final boolean animiraj;
        private double kut;
        private Timer timer;

        public Ilustracija(int tip, int velicina, boolean animiraj) {
            this.tip = tip;
            this.animiraj = animiraj;
            setPreferredSize(new Dimension(velicina, velicina));
            setOpaque(false);
        }

        @Override
        public void addNotify() {
            super.addNotify();
            if (animiraj) {
                timer = new Timer(30, e -> {
                    kut += 0.06;
                    repaint();
                });
                timer.start();
            }
        }

        @Override
        public void removeNotify() {
            if (timer != null) timer.stop();
            super.removeNotify();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = glatko(g);
            int w = getWidth(), h = getHeight(), s = Math.min(w, h);
            g2.setColor(new Color(255, 255, 255, 30));
            g2.fillOval(w / 2 - s / 2, h / 2 - s / 2, s, s);
            g2.setColor(new Color(255, 255, 255, 22));
            g2.fillOval(w / 2 - s * 4 / 10, h / 2 - s * 4 / 10, s * 8 / 10, s * 8 / 10);
            if (animiraj) {
                g2.translate(0, -Math.abs(Math.sin(kut * 0.5)) * s * 0.06);
                g2.rotate(kut, w / 2.0, h / 2.0);
            }
            ikona(g2, tip, w / 2.0, h / 2.0, s * 0.66, tip == 0 ? new Color(255, 214, 96) : Color.WHITE, dolje());
            g2.dispose();
        }
    }

    // ---------- Okrugla značka s ikonom (za kartice sa statistikom) ----------
    public static class Bedz extends JComponent {
        private final int tip;
        private final Color boja;

        public Bedz(int tip, Color boja) {
            this.tip = tip;
            this.boja = boja;
            setPreferredSize(new Dimension(54, 54));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = glatko(g);
            int s = Math.min(getWidth(), getHeight());
            int x = (getWidth() - s) / 2, y = (getHeight() - s) / 2;
            g2.setPaint(new GradientPaint(x, y, boja.brighter(), x + s, y + s, boja.darker()));
            g2.fillOval(x, y, s, s);
            ikona(g2, tip, x + s / 2.0, y + s / 2.0, s * 0.62, Color.WHITE, boja);
            g2.dispose();
        }
    }

    // ---------- Posebni prikazi kolona u tabeli ----------

    // Kolona s rangom: prva tri mjesta dobiju zlatni/srebrni/bronzani krug
    public static void rangKolona(JTable t, int kolona) {
        t.getColumnModel().getColumn(kolona).setMaxWidth(70);
        t.getColumnModel().getColumn(kolona).setCellRenderer(new DefaultTableCellRenderer() {
            private int rang;

            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                           boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, "", sel, false, row, col);
                setBackground(UIStil.redBoja(sel, row));
                try {
                    rang = Integer.parseInt(String.valueOf(v));
                } catch (NumberFormatException e) {
                    rang = 0;
                }
                return this;
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = glatko(g);
                int d = 26;
                int x = (getWidth() - d) / 2, y = (getHeight() - d) / 2;
                Color boja = rang == 1 ? new Color(236, 178, 30) : rang == 2 ? new Color(160, 170, 184)
                        : rang == 3 ? new Color(200, 124, 58) : null;
                if (boja != null) {
                    g2.setColor(boja);
                    g2.fillOval(x, y, d, d);
                }
                g2.setFont(g2.getFont().deriveFont(Font.BOLD));
                g2.setColor(boja != null ? Color.WHITE : UIStil.tekstSivi());
                String tekst = String.valueOf(rang);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(tekst, x + (d - fm.stringWidth(tekst)) / 2, y + (d + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        });
    }

    // Kolona s golrazlikom: zeleno (+), crveno (-)
    public static void golRazlika(JTable t, int kolona) {
        t.getColumnModel().getColumn(kolona).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                           boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, false, row, col);
                int n = 0;
                try {
                    n = Integer.parseInt(String.valueOf(v));
                } catch (NumberFormatException ignored) {
                }
                setText(n > 0 ? "+" + n : String.valueOf(n));
                setBackground(UIStil.redBoja(sel, row));
                setForeground(n > 0 ? new Color(34, 160, 100) : n < 0 ? new Color(220, 70, 70) : UIStil.tekstSivi());
                setHorizontalAlignment(SwingConstants.CENTER);
                return this;
            }
        });
    }

    // Istaknuta kolona (npr. bodovi)
    public static void istaknuta(JTable t, int kolona) {
        t.getColumnModel().getColumn(kolona).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                           boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, false, row, col);
                setBackground(UIStil.redBoja(sel, row));
                setForeground(UIStil.akcent());
                setFont(getFont().deriveFont(Font.BOLD, getFont().getSize2D() + 1f));
                setHorizontalAlignment(SwingConstants.CENTER);
                return this;
            }
        });
    }

    // Centrirane brojčane kolone
    public static void centriraj(JTable t, int... kolone) {
        for (int k : kolone) {
            t.getColumnModel().getColumn(k).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                               boolean foc, int row, int col) {
                    super.getTableCellRendererComponent(tb, v, sel, false, row, col);
                    setBackground(UIStil.redBoja(sel, row));
                    setForeground(UIStil.tekst());
                    setHorizontalAlignment(SwingConstants.CENTER);
                    return this;
                }
            });
        }
    }
}
