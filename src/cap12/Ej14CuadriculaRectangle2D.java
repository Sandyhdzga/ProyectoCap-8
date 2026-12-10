package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/** Ejercicio 12.14 - Cuadrícula de 10 x 10 con Rectangle2D.Double y Graphics2D.draw. */
public class Ej14CuadriculaRectangle2D extends JPanel {
    private static final int CELDAS = 10, TAM = 35, MARGEN = 20;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(new Color(0, 110, 60));
        for (int fila = 0; fila < CELDAS; fila++)
            for (int col = 0; col < CELDAS; col++)
                g2d.draw(new Rectangle2D.Double(MARGEN + col * TAM, MARGEN + fila * TAM, TAM, TAM));
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.14 Cuadricula 10x10 (Rectangle2D.Double)", new Ej14CuadriculaRectangle2D(), 400, 400);
    }
}
