package cap12;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 12.23 - Gráficos de tortuga (ejercicio 7.21) con interfaz gráfica.
 * Comandos: 1 pluma arriba, 2 pluma abajo, 3 voltear a la derecha, 4 voltear a la izquierda,
 * 5,N avanzar N espacios, 6 imprimir el piso (aquí ya se ve dibujado), 9 fin de datos.
 * Cada espacio equivale a ESCALA píxeles. Se dibujan líneas (no asteriscos) con Java 2D.
 */
public class Ej23GraficosTortuga extends JPanel {
    private static final int PISO = 20;      // piso de 20 x 20
    private static final int ESCALA = 20;    // píxeles por espacio

    private int fila = 0, columna = 0;       // la tortuga empieza en (0, 0)
    private int direccion = 0;               // 0 = derecha, 1 = abajo, 2 = izquierda, 3 = arriba
    private boolean plumaAbajo = false;      // la pluma empieza arriba
    private final List<Line2D.Double> trazos = new ArrayList<>();

    private final JTextField campoPasos = new JTextField("5", 3);
    private final JTextArea programa = new JTextArea(
            "2\n5,12\n3\n5,12\n3\n5,12\n3\n5,12\n1\n6\n9", 12, 8);
    private final JLabel estado = new JLabel();
    private final Lienzo lienzo = new Lienzo();

    public Ej23GraficosTortuga() {
        super(new BorderLayout());
        JPanel botones = new JPanel(new FlowLayout());
        botones.add(boton("Pluma arriba (1)", () -> plumaAbajo = false));
        botones.add(boton("Pluma abajo (2)", () -> plumaAbajo = true));
        botones.add(boton("Derecha (3)", () -> direccion = (direccion + 1) % 4));
        botones.add(boton("Izquierda (4)", () -> direccion = (direccion + 3) % 4));
        botones.add(new JLabel("Avanzar:"));
        botones.add(campoPasos);
        botones.add(boton("Ir (5)", () -> avanzar(leerPasos())));
        botones.add(boton("Limpiar", this::reiniciar));
        add(botones, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);

        JPanel lateral = new JPanel(new BorderLayout());
        lateral.add(new JLabel(" Programa de la tortuga:"), BorderLayout.NORTH);
        lateral.add(new JScrollPane(programa), BorderLayout.CENTER);
        lateral.add(boton("Ejecutar programa", this::ejecutarPrograma), BorderLayout.SOUTH);
        add(lateral, BorderLayout.EAST);
        add(estado, BorderLayout.SOUTH);
        actualizarEstado();
    }

    private JButton boton(String texto, Runnable accion) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> { accion.run(); actualizarEstado(); lienzo.repaint(); });
        return b;
    }

    private int leerPasos() {
        try { return Math.max(0, Integer.parseInt(campoPasos.getText().trim())); }
        catch (NumberFormatException e) { return 0; }
    }

    private void reiniciar() {
        fila = 0; columna = 0; direccion = 0; plumaAbajo = false;
        trazos.clear();
    }

    private static final int[] DF = { 0, 1, 0, -1 };   // cambio de fila por dirección
    private static final int[] DC = { 1, 0, -1, 0 };   // cambio de columna por dirección

    private void avanzar(int pasos) {
        for (int i = 0; i < pasos; i++) {
            int nf = fila + DF[direccion], nc = columna + DC[direccion];
            if (nf < 0 || nf >= PISO || nc < 0 || nc >= PISO) break;   // no sale del piso
            if (plumaAbajo)
                trazos.add(new Line2D.Double(columna, fila, nc, nf));
            fila = nf; columna = nc;
        }
    }

    private void ejecutarPrograma() {
        for (String linea : programa.getText().split("\\R")) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            String[] partes = linea.split("[,\\s]+");
            try {
                switch (Integer.parseInt(partes[0])) {
                    case 1: plumaAbajo = false; break;
                    case 2: plumaAbajo = true; break;
                    case 3: direccion = (direccion + 1) % 4; break;
                    case 4: direccion = (direccion + 3) % 4; break;
                    case 5: avanzar(partes.length > 1 ? Integer.parseInt(partes[1]) : 10); break;
                    case 6: break;                       // el piso ya está dibujado en pantalla
                    case 9: return;                      // centinela: fin de los datos
                    default: break;                      // comando desconocido: se ignora
                }
            } catch (NumberFormatException e) {
                estado.setText("Comando invalido: " + linea);
                return;
            }
        }
    }

    private void actualizarEstado() {
        String[] nombres = { "derecha", "abajo", "izquierda", "arriba" };
        estado.setText(String.format(" Posicion (fila %d, columna %d) | mirando hacia %s | pluma %s",
                fila, columna, nombres[direccion], plumaAbajo ? "abajo" : "arriba"));
    }

    private class Lienzo extends JPanel {
        Lienzo() { setPreferredSize(new Dimension(PISO * ESCALA + 40, PISO * ESCALA + 40)); setBackground(Color.WHITE); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int m = 20;
            g2d.translate(m, m);

            g2d.setColor(new Color(225, 225, 225));            // cuadrícula del piso
            for (int i = 0; i < PISO; i++) {
                g2d.drawLine(i * ESCALA, 0, i * ESCALA, (PISO - 1) * ESCALA);
                g2d.drawLine(0, i * ESCALA, (PISO - 1) * ESCALA, i * ESCALA);
            }

            g2d.setColor(new Color(0, 90, 160));               // trazos
            g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            for (Line2D.Double t : trazos)
                g2d.draw(new Line2D.Double(t.x1 * ESCALA, t.y1 * ESCALA, t.x2 * ESCALA, t.y2 * ESCALA));

            // la tortuga: triángulo orientado según la dirección
            double cx = columna * ESCALA, cy = fila * ESCALA;
            g2d.translate(cx, cy);
            g2d.rotate(Math.toRadians(90 * direccion));
            GeneralPath tortuga = new GeneralPath();
            tortuga.moveTo(9, 0); tortuga.lineTo(-6, -6); tortuga.lineTo(-6, 6); tortuga.closePath();
            g2d.setColor(plumaAbajo ? new Color(200, 40, 40) : new Color(60, 160, 60));
            g2d.fill(tortuga);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.23 Graficos de tortuga", new Ej23GraficosTortuga(), 800, 500);
    }
}
