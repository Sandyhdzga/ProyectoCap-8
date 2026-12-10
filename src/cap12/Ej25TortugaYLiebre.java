package cap12;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Point2D;
import java.util.Random;

/**
 * Ejercicio 12.25 - La tortuga y la liebre (7.28) en versión gráfica. La "montaña" es un arco
 * (Arc2D) de la esquina inferior izquierda a la superior derecha; la carrera mide 300 posiciones.
 * Reglas (figura 7.34): se genera i en 1..10.
 *   Tortuga: 1-5 paso pesado rápido (+3), 6-7 resbalón (-6), 8-10 paso pesado lento (+1).
 *   Liebre : 1-2 duerme (0), 3-4 gran salto (+9), 5 gran resbalón (-12), 6-8 pequeño salto (+1),
 *            9-10 pequeño resbalón (-2).
 * Si ambas caen en la misma posición, la tortuga muerde a la liebre y aparece OUCH!!!
 */
public class Ej25TortugaYLiebre extends JPanel {
    private static final int META = 300;
    private int tortuga = 1, liebre = 1;
    private String mensaje = "Pulse \"Iniciar carrera\"";
    private final Random azar = new Random();
    private final Timer reloj;
    private final Lienzo lienzo = new Lienzo();

    public Ej25TortugaYLiebre() {
        super(new BorderLayout());
        reloj = new Timer(15, e -> tic());
        JButton iniciar = new JButton("Iniciar carrera");
        iniciar.addActionListener(e -> {
            tortuga = 1; liebre = 1;
            mensaje = "PUM!!! Y ARRANCAN!!!";
            reloj.restart();
        });
        add(iniciar, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);

    }

    /** Un tic del reloj. */
    void tic() {
        int i = 1 + azar.nextInt(10);
        if (i <= 5) tortuga += 3; else if (i <= 7) tortuga -= 6; else tortuga += 1;
        int j = 1 + azar.nextInt(10);
        if (j <= 2) { /* duerme */ }
        else if (j <= 4) liebre += 9;
        else if (j == 5) liebre -= 12;
        else if (j <= 8) liebre += 1;
        else liebre -= 2;
        tortuga = Math.max(1, tortuga);
        liebre = Math.max(1, liebre);

        boolean tortugaLlega = tortuga >= META, liebreLlega = liebre >= META;
        if (tortugaLlega || liebreLlega) {
            tortuga = Math.min(tortuga, META);
            liebre = Math.min(liebre, META);
            // si ambas llegan en el mismo tic se favorece a la tortuga (la más débil)
            mensaje = tortugaLlega ? "LA TORTUGA GANA!!! YAY!!!" : "La liebre gana. Que mal.";
            reloj.stop();
        } else if (tortuga == liebre) {
            mensaje = "OUCH!!!";
        } else {
            mensaje = "T = " + tortuga + "   H = " + liebre;
        }
        lienzo.repaint();
    }

    private class Lienzo extends JPanel {
        Lienzo() { setPreferredSize(new Dimension(640, 440)); }

        /** Posición (1..META) -> punto sobre el arco. */
        Point2D.Double puntoEnArco(int posicion, double izq, double abajo, double ancho, double alto) {
            double theta = (posicion - 1) / (double) (META - 1) * Math.PI / 2;
            return new Point2D.Double(izq + ancho - ancho * Math.cos(theta), abajo - alto * Math.sin(theta));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double izq = 30, abajo = getHeight() - 40, ancho = getWidth() - 80, alto = getHeight() - 110;

            // la montaña: cuarto de elipse con centro en (izq + ancho, abajo)
            g2d.setColor(new Color(110, 90, 70));
            g2d.setStroke(new BasicStroke(5f));
            g2d.draw(new Arc2D.Double(izq, abajo - alto, 2 * ancho, 2 * alto, 90, 90, Arc2D.OPEN));
            g2d.setStroke(new BasicStroke(1f));

            Point2D.Double meta = puntoEnArco(META, izq, abajo, ancho, alto);
            g2d.setColor(Color.RED);
            g2d.drawLine((int) meta.x, (int) meta.y - 25, (int) meta.x, (int) meta.y);
            g2d.drawString("META", (int) meta.x - 40, (int) meta.y - 28);

            g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
            Point2D.Double pt = puntoEnArco(tortuga, izq, abajo, ancho, alto);
            Point2D.Double ph = puntoEnArco(liebre, izq, abajo, ancho, alto);
            g2d.setColor(new Color(30, 130, 50));
            g2d.fillOval((int) pt.x - 10, (int) pt.y - 10, 20, 20);
            g2d.setColor(Color.WHITE);
            g2d.drawString("T", (int) pt.x - 5, (int) pt.y + 6);
            g2d.setColor(new Color(200, 110, 20));
            g2d.fillOval((int) ph.x - 10, (int) ph.y - 24, 20, 20);
            g2d.setColor(Color.WHITE);
            g2d.drawString("H", (int) ph.x - 6, (int) ph.y - 8);

            g2d.setColor(tortuga == liebre ? Color.RED : Color.BLACK);
            g2d.drawString(mensaje, 20, 30);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.25 La tortuga y la liebre", new Ej25TortugaYLiebre(), 640, 480);
    }
}
