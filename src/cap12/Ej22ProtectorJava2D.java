package cap12;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Ejercicio 12.22 - Protector con la API Java 2D: rectángulos y elipses con degradados al azar (GradientPaint). */
public class Ej22ProtectorJava2D extends JPanel implements ActionListener {
    private static final int FIGURAS_MAX = 45;

    private static class Figura {
        Shape forma;
        GradientPaint degradado;   // null para líneas
        Color colorLinea;
        float grosor;
    }

    private final List<Figura> figuras = new ArrayList<>();
    private final Random azar = new Random();
    private final Timer temporizador = new Timer(90, this);

    public Ej22ProtectorJava2D() { temporizador.start(); }

    private Color colorAzar() { return new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256)); }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (figuras.size() >= FIGURAS_MAX) figuras.clear();
        int w = Math.max(100, getWidth()), h = Math.max(100, getHeight());
        double x = azar.nextInt(w - 60), y = azar.nextInt(h - 60);
        double ancho = 30 + azar.nextInt(120), alto = 30 + azar.nextInt(120);

        Figura f = new Figura();
        switch (azar.nextInt(4)) {
            case 0: f.forma = new Rectangle2D.Double(x, y, ancho, alto); break;
            case 1: f.forma = new Ellipse2D.Double(x, y, ancho, alto); break;
            case 2: f.forma = new RoundRectangle2D.Double(x, y, ancho, alto, 30, 30); break;
            default:
                f.forma = new Line2D.Double(x, y, x + ancho, y + alto);
                f.colorLinea = colorAzar();
                f.grosor = 1 + azar.nextInt(8);
        }
        if (f.colorLinea == null) {
            f.degradado = new GradientPaint((float) x, (float) y, colorAzar(),
                    (float) (x + ancho), (float) (y + alto), colorAzar(), azar.nextBoolean());
        }
        figuras.add(f);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for (Figura f : figuras) {
            if (f.degradado != null) {
                g2d.setPaint(f.degradado);
                g2d.fill(f.forma);
            } else {
                g2d.setColor(f.colorLinea);
                g2d.setStroke(new BasicStroke(f.grosor));
                g2d.draw(f.forma);
            }
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.22 Protector con Java 2D (degradados)", new Ej22ProtectorJava2D(), 560, 440);
    }
}
