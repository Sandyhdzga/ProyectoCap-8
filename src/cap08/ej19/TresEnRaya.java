package cap08.ej19;

import java.util.Scanner;

/**
 * Ejercicio 8.19 - Tres en raya (3 x 3), modo de dos jugadores o contra la computadora.
 * Tablero: 0 = vacío, 1 = jugador 1, 2 = jugador 2.
 */
public class TresEnRaya {
    private final int[][] tablero = new int[3][3];

    public TresEnRaya() { }  // el arreglo de enteros ya inicia en ceros

    public boolean casillaVacia(int fila, int columna) { return tablero[fila][columna] == 0; }

    public boolean mover(int fila, int columna, int jugador) {
        if (fila < 0 || fila > 2 || columna < 0 || columna > 2 || !casillaVacia(fila, columna))
            return false;
        tablero[fila][columna] = jugador;
        return true;
    }

    public boolean gano(int jugador) {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador) return true;
            if (tablero[0][i] == jugador && tablero[1][i] == jugador && tablero[2][i] == jugador) return true;
        }
        return (tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador)
            || (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador);
    }

    public boolean tableroLleno() {
        for (int[] fila : tablero) for (int c : fila) if (c == 0) return false;
        return true;
    }

    public void imprimir() {
        char[] simbolo = { ' ', 'X', 'O' };
        System.out.println();
        for (int f = 0; f < 3; f++) {
            System.out.printf("  %c | %c | %c%n", simbolo[tablero[f][0]], simbolo[tablero[f][1]], simbolo[tablero[f][2]]);
            if (f < 2) System.out.println(" ---+---+---");
        }
        System.out.println();
    }

    /** Movimiento de la computadora: ganar, bloquear, centro, esquina, lo que haya. */
    public int[] movimientoComputadora(int yo) {
        int rival = 3 - yo;
        int[] m = buscarGanador(yo);
        if (m == null) m = buscarGanador(rival);
        if (m != null) return m;
        if (casillaVacia(1, 1)) return new int[] { 1, 1 };
        int[][] esquinas = { {0, 0}, {0, 2}, {2, 0}, {2, 2} };
        for (int[] e : esquinas) if (casillaVacia(e[0], e[1])) return e;
        for (int f = 0; f < 3; f++) for (int c = 0; c < 3; c++) if (casillaVacia(f, c)) return new int[] { f, c };
        return null;
    }

    private int[] buscarGanador(int jugador) {
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (!casillaVacia(f, c)) continue;
                tablero[f][c] = jugador;
                boolean gana = gano(jugador);
                tablero[f][c] = 0;
                if (gana) return new int[] { f, c };
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("=== TRES EN RAYA ===");
        System.out.print("Numero de jugadores humanos (1 o 2): ");
        int humanos = in.nextInt();
        int turnoHumano = 1; // con 1 jugador humano, cual turno desea
        if (humanos == 1) {
            System.out.print("Desea jugar primero (1) o segundo (2)? ");
            turnoHumano = in.nextInt();
        }

        TresEnRaya juego = new TresEnRaya();
        int jugador = 1;
        juego.imprimir();
        while (true) {
            boolean esComputadora = humanos == 1 && jugador != turnoHumano;
            if (esComputadora) {
                int[] m = juego.movimientoComputadora(jugador);
                juego.mover(m[0], m[1], jugador);
                System.out.printf("La computadora (%c) juega en fila %d, columna %d%n",
                        jugador == 1 ? 'X' : 'O', m[0] + 1, m[1] + 1);
            } else {
                boolean valido;
                do {
                    System.out.printf("Jugador %d (%c), fila y columna (1-3): ", jugador, jugador == 1 ? 'X' : 'O');
                    int f = in.nextInt() - 1, c = in.nextInt() - 1;
                    valido = juego.mover(f, c, jugador);
                    if (!valido) System.out.println("Movimiento invalido; la casilla debe existir y estar vacia.");
                } while (!valido);
            }
            juego.imprimir();
            if (juego.gano(jugador)) {
                System.out.printf("Gana el jugador %d (%c)!%n", jugador, jugador == 1 ? 'X' : 'O');
                break;
            }
            if (juego.tableroLleno()) {
                System.out.println("Empate.");
                break;
            }
            jugador = 3 - jugador;
        }
    }
}
