package cap09.ej08;

/** Trapecio: al menos un par de lados opuestos paralelos. */
public class Trapezoide extends Cuadrilatero {
    public Trapezoide(Punto p1, Punto p2, Punto p3, Punto p4) {
        super(p1, p2, p3, p4);
        if (!ladosParalelos(0, 2) && !ladosParalelos(1, 3))
            throw new IllegalArgumentException("Un trapecio necesita un par de lados opuestos paralelos");
    }

    /** Área = (base mayor + base menor) / 2 * altura. */
    public double area() {
        boolean paralelos02 = ladosParalelos(0, 2);
        int base1 = paralelos02 ? 0 : 1, base2 = paralelos02 ? 2 : 3;
        double[] v = vector(base1);
        double[] w = vector(base1 == 0 ? 1 : 2);
        double altura = Math.abs(producto(v, w)) / lado(base1);
        return (lado(base1) + lado(base2)) / 2.0 * altura;
    }
}
