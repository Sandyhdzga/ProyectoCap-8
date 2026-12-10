package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.GeneralPath;
import java.util.Random;

/** Ejercicio 12.9 - Triángulos aleatorios rellenos con GeneralPath y Graphics2D.fill. Clic = nuevos. */
public class Ej09TriangulosAleatorios extends JPanel {
    private long semilla = System.nanoTime();

    public Ej09TriangulosAleatorios() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { semilla = System.nanoTime(); repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Random azar = new Random(semilla);
        int w = getWidth(), h = getHeight();

        for (int i = 0; i < 10; i++) {
            GeneralPath triangulo = new GeneralPath();
            triangulo.moveTo(azar.nextInt(w), azar.nextInt(h));
            triangulo.lineTo(azar.nextInt(w), azar.nextInt(h));
            triangulo.lineTo(azar.nextInt(w), azar.nextInt(h));
            triangulo.closePath();
            g2d.setColor(new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256), 200));
            g2d.fill(triangulo);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.9 Triangulos aleatorios (clic = nuevos)", new Ej09TriangulosAleatorios(), 450, 400);
    }
}
