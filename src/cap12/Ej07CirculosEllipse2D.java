package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

/** Ejercicio 12.7 - Los mismos círculos con Ellipse2D.Double y Graphics2D.draw. */
public class Ej07CirculosEllipse2D extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        double cx = getWidth() / 2.0, cy = getHeight() / 2.0;
        g2d.setColor(Color.RED);
        for (int i = 1; i <= 8; i++) {
            double r = 10.0 * i;
            g2d.draw(new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r));
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.7 Circulos concentricos (Ellipse2D.Double)", new Ej07CirculosEllipse2D(), 300, 300);
    }
}
