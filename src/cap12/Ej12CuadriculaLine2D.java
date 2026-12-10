package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;

/** Ejercicio 12.12 - Cuadrícula de 8 x 8 con Line2D.Double y Graphics2D.draw. */
public class Ej12CuadriculaLine2D extends JPanel {
    private static final int CELDAS = 8, TAM = 40, MARGEN = 20;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);
        double fin = MARGEN + CELDAS * TAM;
        for (int i = 0; i <= CELDAS; i++) {
            double p = MARGEN + i * TAM;
            g2d.draw(new Line2D.Double(MARGEN, p, fin, p));
            g2d.draw(new Line2D.Double(p, MARGEN, p, fin));
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.12 Cuadricula 8x8 (Line2D.Double)", new Ej12CuadriculaLine2D(), 360, 360);
    }
}
