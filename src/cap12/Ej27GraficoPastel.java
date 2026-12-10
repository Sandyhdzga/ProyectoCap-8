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
import java.awt.geom.Arc2D;

/** Ejercicio 12.27 - Gráfico de pastel de cuatro valores con Arc2D.Double y Graphics2D.fill. */
public class Ej27GraficoPastel extends JPanel {
    private static final Color[] COLORES = { new Color(66, 133, 244), new Color(234, 67, 53),
            new Color(251, 188, 5), new Color(52, 168, 83) };
    private final JTextField[] campos = new JTextField[4];
    private double[] valores = { 40, 25, 20, 15 };
    private final Lienzo lienzo = new Lienzo();

    public Ej27GraficoPastel() {
        super(new BorderLayout());
        JPanel norte = new JPanel(new FlowLayout());
        for (int i = 0; i < 4; i++) {
            campos[i] = new JTextField(String.valueOf((int) valores[i]), 5);
            norte.add(new JLabel("Valor " + (i + 1) + ":"));
            norte.add(campos[i]);
        }
        JButton graficar = new JButton("Graficar");
        graficar.addActionListener(e -> leer());
        norte.add(graficar);
        add(norte, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
    }

    private void leer() {
        try {
            double[] nuevos = new double[4];
            double suma = 0;
            for (int i = 0; i < 4; i++) {
                nuevos[i] = Double.parseDouble(campos[i].getText().trim());
                if (nuevos[i] < 0) throw new NumberFormatException();
                suma += nuevos[i];
            }
            if (suma <= 0) throw new NumberFormatException();
            valores = nuevos;
            lienzo.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduzca cuatro numeros >= 0 con suma mayor que 0.",
                    "Dato invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private class Lienzo extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double suma = 0;
            for (double v : valores) suma += v;

            int d = Math.min(getWidth() - 220, getHeight() - 40);
            double x = 20, y = (getHeight() - d) / 2.0;
            double inicio = 90;                                   // se parte de las 12 en punto
            for (int i = 0; i < 4; i++) {
                double extension = -360.0 * valores[i] / suma;    // sentido horario
                g2d.setColor(COLORES[i]);
                g2d.fill(new Arc2D.Double(x, y, d, d, inicio, extension, Arc2D.PIE));
                inicio += extension;

                g2d.fillRect((int) x + d + 30, 40 + i * 28, 16, 16);
                g2d.setColor(Color.BLACK);
                g2d.drawString(String.format("Valor %d: %.1f (%.1f%%)", i + 1, valores[i], 100 * valores[i] / suma),
                        (int) x + d + 54, 53 + i * 28);
            }
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.27 Grafico de pastel (Arc2D)", new Ej27GraficoPastel(), 620, 400);
    }
}
