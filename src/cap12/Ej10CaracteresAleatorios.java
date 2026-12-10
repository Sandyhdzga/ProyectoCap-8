package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

/** Ejercicio 12.10 - Caracteres al azar en distintos tamaños y colores de letra. Clic = nuevos. */
public class Ej10CaracteresAleatorios extends JPanel {
    private static final String[] FUENTES = { Font.SERIF, Font.SANS_SERIF, Font.MONOSPACED };
    private long semilla = System.nanoTime();

    public Ej10CaracteresAleatorios() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { semilla = System.nanoTime(); repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Random azar = new Random(semilla);
        for (int i = 0; i < 60; i++) {
            char c = (char) ('A' + azar.nextInt(26));
            if (azar.nextBoolean()) c = Character.toLowerCase(c);
            int estilo = new int[] { Font.PLAIN, Font.BOLD, Font.ITALIC, Font.BOLD + Font.ITALIC }[azar.nextInt(4)];
            g.setFont(new Font(FUENTES[azar.nextInt(FUENTES.length)], estilo, 12 + azar.nextInt(45)));
            g.setColor(new Color(azar.nextInt(220), azar.nextInt(220), azar.nextInt(220)));
            g.drawString(String.valueOf(c), azar.nextInt(Math.max(1, getWidth() - 40)),
                    40 + azar.nextInt(Math.max(1, getHeight() - 50)));
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.10 Caracteres aleatorios (clic = nuevos)", new Ej10CaracteresAleatorios(), 500, 400);
    }
}
