package cap12;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;

/**
 * Ejercicio 12.17 - El usuario introduce radio y coordenadas del centro; se dibuja el círculo
 * (Ellipse2D.Double + Graphics2D.draw) y se muestran diámetro, circunferencia y área.
 */
public class Ej17CirculoRadio extends JPanel {
    private final JTextField campoRadio = new JTextField("60", 5);
    private final JTextField campoX = new JTextField("200", 5);
    private final JTextField campoY = new JTextField("180", 5);
    private final Lienzo lienzo = new Lienzo();

    private double radio = 60, cx = 200, cy = 180;

    public Ej17CirculoRadio() {
        super(new BorderLayout());
        JPanel controles = new JPanel(new FlowLayout());
        controles.add(new JLabel("Radio:")); controles.add(campoRadio);
        controles.add(new JLabel("x:"));     controles.add(campoX);
        controles.add(new JLabel("y:"));     controles.add(campoY);
        JButton dibujar = new JButton("Dibujar");
        dibujar.addActionListener(e -> leerYDibujar());
        controles.add(dibujar);
        add(controles, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
    }

    private void leerYDibujar() {
        try {
            double r = Double.parseDouble(campoRadio.getText().trim());
            double x = Double.parseDouble(campoX.getText().trim());
            double y = Double.parseDouble(campoY.getText().trim());
            if (r <= 0) throw new NumberFormatException("El radio debe ser positivo");
            radio = r; cx = x; cy = y;
            lienzo.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduzca numeros validos (radio > 0).",
                    "Dato invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private class Lienzo extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(new Color(20, 90, 170));
            g2d.draw(new Ellipse2D.Double(cx - radio, cy - radio, 2 * radio, 2 * radio));

            double diametro = 2 * radio;
            double circunferencia = 2 * Math.PI * radio;
            double area = Math.PI * radio * radio;
            g2d.setColor(Color.BLACK);
            g2d.drawString(String.format("Radio = %.2f  Centro = (%.1f, %.1f)", radio, cx, cy), 10, 18);
            g2d.drawString(String.format("Diametro = %.2f", diametro), 10, 34);
            g2d.drawString(String.format("Circunferencia = %.2f", circunferencia), 10, 50);
            g2d.drawString(String.format("Area = %.2f", area), 10, 66);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.17 Circulo con Ellipse2D.Double", new Ej17CirculoRadio(), 420, 400);
    }
}
