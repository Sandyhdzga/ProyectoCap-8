package cap12;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.GeneralPath;

/** Ejercicio 12.16 - Cubo en perspectiva oblicua con GeneralPath y Graphics2D.draw. */
public class Ej16Cubo extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double x = 70, y = 140, lado = 150, dx = 70, dy = 70;   // cara frontal y desplazamiento de la trasera

        GeneralPath visibles = new GeneralPath();
        // cara frontal
        visibles.moveTo(x, y);
        visibles.lineTo(x + lado, y);
        visibles.lineTo(x + lado, y + lado);
        visibles.lineTo(x, y + lado);
        visibles.closePath();
        // cara superior y lateral derecha (aristas que van hacia atrás y bordes traseros visibles)
        visibles.moveTo(x, y);                 visibles.lineTo(x + dx, y - dy);
        visibles.moveTo(x + lado, y);          visibles.lineTo(x + lado + dx, y - dy);
        visibles.moveTo(x + lado, y + lado);   visibles.lineTo(x + lado + dx, y + lado - dy);
        visibles.moveTo(x + dx, y - dy);       visibles.lineTo(x + lado + dx, y - dy);
        visibles.moveTo(x + lado + dx, y - dy); visibles.lineTo(x + lado + dx, y + lado - dy);

        GeneralPath ocultas = new GeneralPath();
        ocultas.moveTo(x + dx, y - dy);            ocultas.lineTo(x + dx, y + lado - dy);
        ocultas.moveTo(x + dx, y + lado - dy);     ocultas.lineTo(x + lado + dx, y + lado - dy);
        ocultas.moveTo(x, y + lado);               ocultas.lineTo(x + dx, y + lado - dy);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.draw(visibles);
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[] { 6f, 6f }, 0f));
        g2d.draw(ocultas);
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.16 Cubo (GeneralPath)", new Ej16Cubo(), 380, 340);
    }
}
