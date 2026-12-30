package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;


public class Logo {
    private static final int SIRINA = 2480;
    private static final int VISINA = 1951;
    private static final int[][][] DIJELOVI = {
            // slovo M
            {{1194, 484}, {803, 873}, {0, 73}, {2, 1951}, {266, 1685}, {266, 714},
                    {268, 713}, {804, 1251}, {1193, 863}},
            // uspravni dio slova L
            {{1677, 0}, {1411, 266}, {1411, 1238}, {1677, 971}},
            // donji dio slova L
            {{1414, 1602}, {2480, 1602}, {2480, 1334}, {1679, 1334}}
    };

    private static Path2D oblik() {
        Path2D p = new Path2D.Double();
        for (int[][] dio : DIJELOVI) {
            p.moveTo(dio[0][0], dio[0][1]);
            for (int i = 1; i < dio.length; i++) p.lineTo(dio[i][0], dio[i][1]);
            p.closePath();
        }
        return p;
    }

    private static void nacrtaj(Graphics g, double x, double y, double sirina, double visina, Color boja) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        double mjera = Math.min(sirina / SIRINA, visina / VISINA);
        g2.translate(x + (sirina - SIRINA * mjera) / 2, y + (visina - VISINA * mjera) / 2);
        g2.scale(mjera, mjera);
        g2.setColor(boja);
        g2.fill(oblik());
        g2.dispose();
    }

    public static ImageIcon slika(int visina, Color boja) {
        int sirina = (int) Math.ceil(visina * (double) SIRINA / VISINA);
        BufferedImage i = new BufferedImage(sirina, visina, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = i.createGraphics();
        nacrtaj(g, 0, 0, sirina, visina, boja);
        g.dispose();
        return new ImageIcon(i);
    }

    public static List<Image> ikone() {
        List<Image> lista = new ArrayList<>();
        for (int s : new int[]{16, 32, 48, 64, 128, 256}) {
            BufferedImage i = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = i.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Color.WHITE);
            g.fill(new RoundRectangle2D.Double(0, 0, s, s, s / 4.0, s / 4.0));
            nacrtaj(g, s * 0.08, s * 0.08, s * 0.84, s * 0.84, Color.BLACK);
            g.dispose();
            lista.add(i);
        }
        return lista;
    }
}
