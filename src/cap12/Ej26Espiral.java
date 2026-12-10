package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/** Ejercicio 12.26 - Espiral con Graphics.drawPolyline (figura 12.33). */
public class Ej26Espiral extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cx = getWidth() / 2, cy = getHeight() / 2;
        int puntos = 600;
        int[] xs = new int[puntos], ys = new int[puntos];
        for (int i = 0; i < puntos; i++) {
            double angulo = i * 0.08;
            double radio = 0.4 * i * 0.55;     // el radio crece de forma lineal con el ángulo
            xs[i] = cx + (int) Math.round(radio * Math.cos(angulo));
            ys[i] = cy + (int) Math.round(radio * Math.sin(angulo));
        }
        g.setColor(new Color(120, 20, 140));
        g.drawPolyline(xs, ys, puntos);
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.26 Espiral (drawPolyline)", new Ej26Espiral(), 420, 420);
    }
}
