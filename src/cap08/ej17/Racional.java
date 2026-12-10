package cap08.ej17;

/** Ejercicio 8.17 - Números racionales siempre almacenados en forma reducida. */
public class Racional {
    private int numerador;
    private int denominador;

    public Racional() { this(0, 1); }

    public Racional(int numerador, int denominador) {
        if (denominador == 0) throw new IllegalArgumentException("El denominador no puede ser cero");
        if (denominador < 0) { numerador = -numerador; denominador = -denominador; }
        int g = mcd(Math.abs(numerador), denominador);
        this.numerador = numerador / g;
        this.denominador = denominador / g;
    }

    private static int mcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a == 0 ? 1 : a;
    }

    public Racional sumar(Racional o) {
        return new Racional(numerador * o.denominador + o.numerador * denominador, denominador * o.denominador);
    }

    public Racional restar(Racional o) {
        return new Racional(numerador * o.denominador - o.numerador * denominador, denominador * o.denominador);
    }

    public Racional multiplicar(Racional o) {
        return new Racional(numerador * o.numerador, denominador * o.denominador);
    }

    public Racional dividir(Racional o) {
        if (o.numerador == 0) throw new ArithmeticException("Division entre un racional igual a cero");
        return new Racional(numerador * o.denominador, denominador * o.numerador);
    }

    /** Forma a/b. */
    @Override
    public String toString() { return numerador + "/" + denominador; }

    /** Formato de punto flotante con el número de decimales indicado. */
    public String aStringDecimal(int digitos) {
        return String.format("%." + digitos + "f", (double) numerador / denominador);
    }
}
