package cap12;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;

/**
 * Ejercicio 12.24 - Versión gráfica del Paseo del caballo (7.22, 7.23 y 7.26).
 * Usa la heurística de accesibilidad (mover siempre a la casilla con menos salidas) y anima
 * el recorrido con un Timer; cada celda muestra el número de movimiento. Al final indica si
 * el paseo es completo (64 movimientos) y si además es cerrado (el movimiento 64 queda a un
 * salto del punto inicial).
 */
public class Ej24PaseoCaballo extends JPanel {
    private static final int N = 8, CELDA = 56;
    private static final int[] HORIZONTAL = { 2, 1, -1, -2, -2, -1, 1, 2 };
    private static final int[] VERTICAL = { -1, -2, -2, -1, 1, 2, 2, 1 };

    private final int[][] tablero = new int[N][N];     // 0 = sin visitar; k = número de movimiento
    private final int[] rutaFila = new int[N * N], rutaCol = new int[N * N];
    private int totalMovimientos;                       // movimientos calculados
    private int mostrados;                              // movimientos ya dibujados
    private final JLabel mensaje = new JLabel("Pulse \"Nuevo paseo\"");
    private final Timer temporizador;
    private final Random azar = new Random();
    private final Lienzo lienzo = new Lienzo();

    public Ej24PaseoCaballo() {
        super(new BorderLayout());
        JButton nuevo = new JButton("Nuevo paseo (casilla inicial al azar)");
        nuevo.addActionListener(e -> nuevoPaseo(azar.nextInt(N), azar.nextInt(N)));
        JButton esquina = new JButton("Desde la esquina (0, 0)");
        esquina.addActionListener(e -> nuevoPaseo(0, 0));
        JPanel norte = new JPanel(new FlowLayout());
        norte.add(nuevo); norte.add(esquina);
        add(norte, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(mensaje, BorderLayout.SOUTH);

        temporizador = new Timer(120, e -> {
            if (mostrados < totalMovimientos) {
                mostrados++;
                lienzo.repaint();
                if (mostrados == totalMovimientos) mensaje.setText(resultado());
            } else {
                ((Timer) e.getSource()).stop();
            }
        });
        nuevoPaseo(0, 0);
    }

    /** Calcula el paseo con la heurística de accesibilidad y arranca la animación. */
    public void nuevoPaseo(int filaInicial, int columnaInicial) {
        for (int[] f : tablero) java.util.Arrays.fill(f, 0);
        int f = filaInicial, c = columnaInicial, k = 1;
        tablero[f][c] = k;
        rutaFila[0] = f; rutaCol[0] = c;

        while (k < N * N) {
            int mejor = -1, mejorAccesibilidad = Integer.MAX_VALUE;
            for (int m = 0; m < 8; m++) {
                int nf = f + VERTICAL[m], nc = c + HORIZONTAL[m];
                if (!libre(nf, nc)) continue;
                int acc = accesibilidad(nf, nc);
                if (acc < mejorAccesibilidad) { mejorAccesibilidad = acc; mejor = m; }
            }
            if (mejor < 0) break;                       // el caballo quedó atrapado
            f += VERTICAL[mejor]; c += HORIZONTAL[mejor];
            k++;
            tablero[f][c] = k;
            rutaFila[k - 1] = f; rutaCol[k - 1] = c;
        }
        totalMovimientos = k;
        mostrados = 0;
        mensaje.setText("Caminando...");
        temporizador.restart();
        lienzo.repaint();
    }

    private boolean libre(int f, int c) {
        return f >= 0 && f < N && c >= 0 && c < N && tablero[f][c] == 0;
    }

    /** Número de casillas libres a las que se puede llegar desde (f, c). */
    private int accesibilidad(int f, int c) {
        int n = 0;
        for (int m = 0; m < 8; m++) if (libre(f + VERTICAL[m], c + HORIZONTAL[m])) n++;
        return n;
    }

    private boolean esCerrado() {
        int df = Math.abs(rutaFila[N * N - 1] - rutaFila[0]), dc = Math.abs(rutaCol[N * N - 1] - rutaCol[0]);
        return (df == 1 && dc == 2) || (df == 2 && dc == 1);
    }

    private String resultado() {
        if (totalMovimientos == N * N)
            return esCerrado() ? "Paseo COMPLETO y CERRADO (64 movimientos)" : "Paseo COMPLETO (64 movimientos), no cerrado";
        return "Paseo incompleto: el caballo hizo " + totalMovimientos + " movimientos";
    }

    private class Lienzo extends JPanel {
        Lienzo() { setPreferredSize(new Dimension(N * CELDA + 20, N * CELDA + 20)); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
            FontMetrics fm = g2d.getFontMetrics();
            int m = 10;
            for (int f = 0; f < N; f++) {
                for (int c = 0; c < N; c++) {
                    g2d.setColor((f + c) % 2 == 0 ? new Color(240, 217, 181) : new Color(181, 136, 99));
                    g2d.fillRect(m + c * CELDA, m + f * CELDA, CELDA, CELDA);
                }
            }
            for (int i = 0; i < mostrados; i++) {
                int f = rutaFila[i], c = rutaCol[i];
                boolean actual = (i == mostrados - 1);
                if (actual) {
                    g2d.setColor(new Color(90, 170, 90));
                    g2d.fillRect(m + c * CELDA, m + f * CELDA, CELDA, CELDA);
                }
                String t = String.valueOf(i + 1);
                g2d.setColor(i == 0 ? new Color(180, 0, 0) : Color.BLACK);
                g2d.drawString(t, m + c * CELDA + (CELDA - fm.stringWidth(t)) / 2,
                        m + f * CELDA + (CELDA + fm.getAscent() - fm.getDescent()) / 2);
            }
            g2d.setColor(Color.BLACK);
            g2d.drawRect(m, m, N * CELDA, N * CELDA);
        }
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.24 Paseo del caballo", new Ej24PaseoCaballo(), 480, 560);
    }
}
