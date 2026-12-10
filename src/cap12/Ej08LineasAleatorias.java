package cap12;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.util.Random;

/**
 * Ejercicio 12.8 - Círculos de 12.7 más líneas aleatorias en colores y grosores aleatorios
 * (Line2D.Double + Graphics2D.draw). Haga clic para generar un nuevo dibujo.
 */
public class Ej08LineasAleatorias extends JPanel {
    private long semilla = System.nanoTime();

    public Ej08LineasAleatorias() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { semilla = System.nanoTime(); repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        double cx = getWidth() / 2.0, cy = getHeight() / 2.0;

        g2d.setColor(Color.GRAY);
        for (int i = 1; i <= 8; i++) {
            double r = 10.0 * i;
            g2d.draw(new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r));
        }

        Random azar = new Random(semilla);
        for (int i = 0; i < 25; i++) {
            g2d.setColor(new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256)));
            g2d.setStroke(new BasicStroke(1 + azar.nextInt(10)));
            g2d.draw(new Line2D.Double(azar.nextInt(getWidth()), azar.nextInt(getHeight()),
                                       azar.nextInt(getWidth()), azar.nextInt(getHeight())));
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.8 Lineas aleatorias (clic = nuevo dibujo)", new Ej08LineasAleatorias(), 400, 400);
    }
}
