package cap12;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Ejercicio 12.20 - El número de líneas antes de borrar se captura en un JTextField (se puede
 * cambiar en cualquier momento; pulse Enter). El manejo del evento usa una clase interna.
 */
public class Ej20ProtectorNumeroLineas extends JPanel implements ActionListener {
    private int lineasMax = 100;
    private final JTextField campoLineas = new JTextField("100", 6);
    private final JLabel estado = new JLabel(" ");
    private final Lienzo lienzo = new Lienzo();
    private final List<int[]> lineas = new ArrayList<>();
    private final List<Color> colores = new ArrayList<>();
    private final Random azar = new Random();
    private final Timer temporizador = new Timer(40, this);

    public Ej20ProtectorNumeroLineas() {
        super(new BorderLayout());
        JPanel norte = new JPanel(new FlowLayout());
        norte.add(new JLabel("Lineas antes de borrar:"));
        norte.add(campoLineas);
        norte.add(estado);
        add(norte, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        campoLineas.addActionListener(new ManejadorCampo());
        temporizador.start();
    }

    /** Clase interna que maneja el evento del JTextField. */
    private class ManejadorCampo implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            try {
                int n = Integer.parseInt(campoLineas.getText().trim());
                if (n < 1) throw new NumberFormatException();
                lineasMax = n;
                estado.setText("Maximo: " + n);
            } catch (NumberFormatException e) {
                estado.setText("Escriba un entero >= 1");
                campoLineas.setText(String.valueOf(lineasMax));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {   // tictac del Timer
        if (lineas.size() >= lineasMax) { lineas.clear(); colores.clear(); }
        int w = Math.max(1, lienzo.getWidth()), h = Math.max(1, lienzo.getHeight());
        lineas.add(new int[] { azar.nextInt(w), azar.nextInt(h), azar.nextInt(w), azar.nextInt(h) });
        colores.add(new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256)));
        lienzo.repaint();
    }

    private class Lienzo extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int i = 0; i < lineas.size(); i++) {
                int[] l = lineas.get(i);
                g.setColor(colores.get(i));
                g.drawLine(l[0], l[1], l[2], l[3]);
            }
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.20 Protector con numero de lineas", new Ej20ProtectorNumeroLineas(), 520, 420);
    }
}
