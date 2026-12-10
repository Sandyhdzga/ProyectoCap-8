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

/** Ejercicio 12.21 - Protector de pantalla que elige al azar distintas figuras (métodos de Graphics). */
public class Ej21ProtectorFiguras extends JPanel implements ActionListener {
    private static final int FIGURAS_MAX = 60;

    private static class Figura {
        int tipo, x, y, ancho, alto;
        Color color;
    }

    private final List<Figura> figuras = new ArrayList<>();
    private final Random azar = new Random();
    private final Timer temporizador = new Timer(80, this);

    public Ej21ProtectorFiguras() { temporizador.start(); }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (figuras.size() >= FIGURAS_MAX) figuras.clear();
        int w = Math.max(60, getWidth()), h = Math.max(60, getHeight());
        Figura f = new Figura();
        f.tipo = azar.nextInt(7);
        f.x = azar.nextInt(w - 40);
        f.y = azar.nextInt(h - 40);
        f.ancho = 20 + azar.nextInt(100);
        f.alto = 20 + azar.nextInt(100);
        f.color = new Color(azar.nextInt(256), azar.nextInt(256), azar.nextInt(256));
        figuras.add(f);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Figura f : figuras) {
            g.setColor(f.color);
            switch (f.tipo) {
                case 0: g.drawLine(f.x, f.y, f.x + f.ancho, f.y + f.alto); break;
                case 1: g.drawRect(f.x, f.y, f.ancho, f.alto); break;
                case 2: g.fillRect(f.x, f.y, f.ancho, f.alto); break;
                case 3: g.drawOval(f.x, f.y, f.ancho, f.alto); break;
                case 4: g.fillOval(f.x, f.y, f.ancho, f.alto); break;
                case 5: g.fillRoundRect(f.x, f.y, f.ancho, f.alto, 25, 25); break;
                default: g.fillArc(f.x, f.y, f.ancho, f.alto, 30, 270); break;
            }
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.21 Protector con figuras", new Ej21ProtectorFiguras(), 520, 420);
    }
}
