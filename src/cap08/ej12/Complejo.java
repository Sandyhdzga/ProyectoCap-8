package cap08.ej12;

/** Ejercicio 8.12 - Números complejos: parteReal + parteImaginaria * i. */
public class Complejo {
    private double parteReal;
    private double parteImaginaria;

    public Complejo() { this(0.0, 0.0); }

    public Complejo(double parteReal, double parteImaginaria) {
        this.parteReal = parteReal;
        this.parteImaginaria = parteImaginaria;
    }

    public Complejo sumar(Complejo otro) {
        return new Complejo(parteReal + otro.parteReal, parteImaginaria + otro.parteImaginaria);
    }

    public Complejo restar(Complejo otro) {
        return new Complejo(parteReal - otro.parteReal, parteImaginaria - otro.parteImaginaria);
    }

    /** Formato (a, b). */
    @Override
    public String toString() { return String.format("(%.1f, %.1f)", parteReal, parteImaginaria); }
}
