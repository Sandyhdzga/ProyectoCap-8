package cap12;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.util.Random;

/**
 * Ejercicio 12.28 - El usuario elige una figura en un JComboBox y se dibuja 20 veces con
 * ubicaciones y medidas aleatorias en paintComponent. El primer elemento (Rectangulo) es la
 * figura predeterminada. (Las clases de 12.29 y 12.30 extienden ésta.)
 */
public class Ej28SeleccionFiguras extends JPanel {
    protected static final String[] FIGURAS = { "Rectangulo", "Ovalo", "Linea", "Rectangulo redondeado" };

    protected final JComboBox<String> selector = new JComboBox<>(FIGURAS);
    protected final JPanel controles = new JPanel(new FlowLayout());
    protected final JPanel lienzo = new Lienzo();
    protected long semilla = System.nanoTime();
    protected Color colorFijo = Color.BLUE;

    public Ej28SeleccionFiguras() {
        super(new BorderLayout());
        controles.add(new JLabel("Figura:"));
        controles.add(selector);
        selector.addActionListener(e -> { semilla = System.nanoTime(); lienzo.repaint(); });
        add(controles, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
    }

    /** Color de cada figura; las subclases lo redefinen. */
    protected Color elegirColor(Random azar) { return colorFijo; }

    private class Lienzo extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Random azar = new Random(semilla);               // misma semilla => mismo dibujo al repintar
            String figura = (String) selector.getSelectedItem();
            int w = Math.max(130, getWidth()), h = Math.max(130, getHeight());
            for (int i = 0; i < 20; i++) {
                int ancho = 20 + azar.nextInt(90), alto = 20 + azar.nextInt(90);
                int x = azar.nextInt(w - ancho), y = azar.nextInt(h - alto);
                Color c = elegirColor(azar);
                g.setColor(c);
                switch (figura) {
                    case "Ovalo": g.fillOval(x, y, ancho, alto); break;
                    case "Linea": g.drawLine(x, y, x + ancho, y + alto); break;
                    case "Rectangulo redondeado": g.fillRoundRect(x, y, ancho, alto, 20, 20); break;
                    default: g.fillRect(x, y, ancho, alto);
                }
                if (!"Linea".equals(figura)) {              // contorno para que se vea también el blanco
                    g.setColor(Color.BLACK);
                    switch (figura) {
                        case "Ovalo": g.drawOval(x, y, ancho, alto); break;
                        case "Rectangulo redondeado": g.drawRoundRect(x, y, ancho, alto, 20, 20); break;
                        default: g.drawRect(x, y, ancho, alto);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.28 Seleccion de figuras", new Ej28SeleccionFiguras(), 520, 440);
    }
}
