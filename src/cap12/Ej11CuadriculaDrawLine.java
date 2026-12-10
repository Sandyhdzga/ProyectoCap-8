package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/** Ejercicio 12.11 - Cuadrícula de 8 x 8 con Graphics.drawLine. */
public class Ej11CuadriculaDrawLine extends JPanel {
    private static final int CELDAS = 8, TAM = 40, MARGEN = 20;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        int fin = MARGEN + CELDAS * TAM;
        for (int i = 0; i <= CELDAS; i++) {                 // 9 líneas por dirección
            int p = MARGEN + i * TAM;
            g.drawLine(MARGEN, p, fin, p);                   // horizontal
            g.drawLine(p, MARGEN, p, fin);                   // vertical
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.11 Cuadricula 8x8 (drawLine)", new Ej11CuadriculaDrawLine(), 360, 360);
    }
}
