package cap12;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.GeneralPath;

/** Ejercicio 12.15 - Tetraedro (4 caras triangulares) con GeneralPath y Graphics2D.draw. */
public class Ej15Tetraedro extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Cuatro vértices proyectados: cima, base izquierda, base derecha y vértice trasero
        double[] cima = { 200, 50 }, izq = { 70, 300 }, der = { 330, 300 }, atras = { 230, 220 };

        // Aristas visibles (línea continua)
        GeneralPath visibles = new GeneralPath();
        visibles.moveTo(cima[0], cima[1]);
        visibles.lineTo(izq[0], izq[1]);
        visibles.lineTo(der[0], der[1]);
        visibles.closePath();                       // cima-izq, izq-der, der-cima
        visibles.moveTo(cima[0], cima[1]);
        visibles.lineTo(atras[0], atras[1]);        // cima-atrás
        visibles.moveTo(der[0], der[1]);
        visibles.lineTo(atras[0], atras[1]);        // der-atrás

        // Arista oculta (línea punteada)
        GeneralPath oculta = new GeneralPath();
        oculta.moveTo(izq[0], izq[1]);
        oculta.lineTo(atras[0], atras[1]);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.draw(visibles);
        g2d.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[] { 6f, 6f }, 0f));
        g2d.setColor(Color.GRAY);
        g2d.draw(oculta);
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.15 Tetraedro (GeneralPath)", new Ej15Tetraedro(), 400, 360);
    }
}
