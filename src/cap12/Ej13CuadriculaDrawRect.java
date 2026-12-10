package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/** Ejercicio 12.13 - Cuadrícula de 10 x 10 con Graphics.drawRect (una celda por rectángulo). */
public class Ej13CuadriculaDrawRect extends JPanel {
    private static final int CELDAS = 10, TAM = 35, MARGEN = 20;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        for (int fila = 0; fila < CELDAS; fila++)
            for (int col = 0; col < CELDAS; col++)
                g.drawRect(MARGEN + col * TAM, MARGEN + fila * TAM, TAM, TAM);
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.13 Cuadricula 10x10 (drawRect)", new Ej13CuadriculaDrawRect(), 400, 400);
    }
}
