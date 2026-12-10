package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/** Ejercicio 12.6 - Ocho círculos concéntricos separados por 10 píxeles, con drawOval. */
public class Ej06CirculosConcentricos extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cx = getWidth() / 2, cy = getHeight() / 2;
        g.setColor(Color.BLUE);
        for (int i = 1; i <= 8; i++) {
            int r = 10 * i;                               // el radio crece 10 px por círculo
            g.drawOval(cx - r, cy - r, 2 * r, 2 * r);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.6 Circulos concentricos (drawOval)", new Ej06CirculosConcentricos(), 300, 300);
    }
}
