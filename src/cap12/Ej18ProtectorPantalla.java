package cap12;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Ejercicio 12.18 - Protector de pantalla con drawLine. Cada paintComponent agrega una línea al azar;
 * al llegar a 100 líneas se borra todo y se empieza de nuevo. La última instrucción es repaint().
 *
 * Observación (pregunta del libro): llamar a repaint() dentro de paintComponent crea un ciclo de
 * repintado sin pausa: la CPU se mantiene al máximo, la animación va a la velocidad que permita el
 * sistema (no a una velocidad controlada) y el hilo de eventos queda muy ocupado. El ejercicio 12.19
 * lo resuelve con un Timer.
 */
public class Ej18ProtectorPantalla extends JPanel {
    private static final int LINEAS_MAX = 100;
    private final List<int[]> lineas = new ArrayList<>();
    private final List<Color> colores = new ArrayList<>();
    private final Random azar = new Random();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (lineas.size() >= LINEAS_MAX) { lineas.clear(); colores.clear(); }

        lineas.add(new int[] { azar.nextInt(getWidth()), azar.nextInt(getHeight()),
                               azar.nextInt(getWidth()), azar.nextInt(getHeight()) });
        colores.add(new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256)));

        for (int i = 0; i < lineas.size(); i++) {
            int[] l = lineas.get(i);
            g.setColor(colores.get(i));
            g.drawLine(l[0], l[1], l[2], l[3]);
        }
        repaint();   // última línea del método, como pide el ejercicio
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.18 Protector de pantalla (repaint)", new Ej18ProtectorPantalla(), 500, 400);
    }
}
