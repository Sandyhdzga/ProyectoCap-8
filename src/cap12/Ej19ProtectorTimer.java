package cap12;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Ejercicio 12.19 - Protector de pantalla controlado por un javax.swing.Timer.
 * La clase implementa ActionListener; el Timer llama a actionPerformed cada RETARDO ms,
 * ahí se agrega una línea y se pide repaint(). paintComponent ya no llama a repaint().
 */
public class Ej19ProtectorTimer extends JPanel implements ActionListener {
    private static final int LINEAS_MAX = 100;
    private static final int RETARDO_MS = 60;   // el libro usa 1000 ms de ejemplo; aquí es más fluido
    private final List<int[]> lineas = new ArrayList<>();
    private final List<Color> colores = new ArrayList<>();
    private final Random azar = new Random();
    private final Timer temporizador;

    public Ej19ProtectorTimer() {
        temporizador = new Timer(RETARDO_MS, this);
        temporizador.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (lineas.size() >= LINEAS_MAX) { lineas.clear(); colores.clear(); }
        int w = Math.max(1, getWidth()), h = Math.max(1, getHeight());
        lineas.add(new int[] { azar.nextInt(w), azar.nextInt(h), azar.nextInt(w), azar.nextInt(h) });
        colores.add(new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256)));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < lineas.size(); i++) {
            int[] l = lineas.get(i);
            g.setColor(colores.get(i));
            g.drawLine(l[0], l[1], l[2], l[3]);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.19 Protector de pantalla (Timer)", new Ej19ProtectorTimer(), 500, 400);
    }
}
