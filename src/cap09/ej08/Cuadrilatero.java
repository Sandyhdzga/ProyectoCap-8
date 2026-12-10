package cap09.ej08;

/**
 * Ejercicio 9.8 - Superclase de la jerarquía.
 * Sus variables de instancia private son los cuatro puntos finales, dados en orden alrededor de la figura.
 */
public class Cuadrilatero {
    private final Punto[] puntos = new Punto[4];

    public Cuadrilatero(Punto p1, Punto p2, Punto p3, Punto p4) {
        puntos[0] = p1; puntos[1] = p2; puntos[2] = p3; puntos[3] = p4;
    }

    public Punto obtenerPunto(int i) { return puntos[i]; }

    /** Longitud del lado i (del punto i al punto i+1). */
    public double lado(int i) { return puntos[i].distanciaA(puntos[(i + 1) % 4]); }

    public double perimetro() { return lado(0) + lado(1) + lado(2) + lado(3); }

    /** Vector del lado i. */
    protected double[] vector(int i) {
        Punto a = puntos[i], b = puntos[(i + 1) % 4];
        return new double[] { b.obtenerX() - a.obtenerX(), b.obtenerY() - a.obtenerY() };
    }

    protected static double producto(double[] u, double[] v) { return u[0] * v[1] - u[1] * v[0]; }   // cruz
    protected static double punto(double[] u, double[] v) { return u[0] * v[0] + u[1] * v[1]; }      // punto
    protected static final double EPS = 1e-9;

    protected boolean ladosParalelos(int i, int j) { return Math.abs(producto(vector(i), vector(j))) < EPS; }

    /** Área por la fórmula del polígono (Gauss), válida para cualquier cuadrilátero simple. */
    protected double areaPorCoordenadas() {
        double suma = 0;
        for (int i = 0; i < 4; i++) {
            Punto a = puntos[i], b = puntos[(i + 1) % 4];
            suma += a.obtenerX() * b.obtenerY() - b.obtenerX() * a.obtenerY();
        }
        return Math.abs(suma) / 2.0;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", puntos[0], puntos[1], puntos[2], puntos[3]);
    }
}
