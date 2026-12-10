package cap08.ej14;

/**
 * Ejercicio 8.14 - Rectangulo definido por las coordenadas de sus cuatro esquinas
 * (dadas en orden alrededor del rectángulo), todas en el primer cuadrante y <= 20.0.
 */
public class Rectangulo {
    private static final double EPS = 1e-9;
    private double[] x = new double[4];
    private double[] y = new double[4];

    public Rectangulo(double x1, double y1, double x2, double y2,
                      double x3, double y3, double x4, double y4) {
        establecer(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    public void establecer(double x1, double y1, double x2, double y2,
                           double x3, double y3, double x4, double y4) {
        double[] nx = { x1, x2, x3, x4 };
        double[] ny = { y1, y2, y3, y4 };
        for (int i = 0; i < 4; i++) {
            if (nx[i] < 0.0 || nx[i] > 20.0 || ny[i] < 0.0 || ny[i] > 20.0)
                throw new IllegalArgumentException(String.format(
                        "(%.1f, %.1f) debe estar en el primer cuadrante y ser <= 20.0", nx[i], ny[i]));
        }
        if (!esRectangulo(nx, ny))
            throw new IllegalArgumentException("Las coordenadas no forman un rectangulo");
        x = nx;
        y = ny;
    }

    /** Cada ángulo es recto (producto punto cero) y los lados opuestos son iguales. */
    private static boolean esRectangulo(double[] x, double[] y) {
        for (int i = 0; i < 4; i++) {
            int j = (i + 1) % 4, k = (i + 2) % 4;
            double ux = x[j] - x[i], uy = y[j] - y[i];
            double vx = x[k] - x[j], vy = y[k] - y[j];
            if (Math.hypot(ux, uy) < EPS) return false;           // lado de longitud cero
            if (Math.abs(ux * vx + uy * vy) > EPS) return false;  // no es ángulo recto
        }
        return Math.abs(lado(x, y, 0) - lado(x, y, 2)) < EPS
            && Math.abs(lado(x, y, 1) - lado(x, y, 3)) < EPS;
    }

    private static double lado(double[] x, double[] y, int i) {
        int j = (i + 1) % 4;
        return Math.hypot(x[j] - x[i], y[j] - y[i]);
    }

    public double longitud() { return Math.max(lado(x, y, 0), lado(x, y, 1)); }
    public double anchura() { return Math.min(lado(x, y, 0), lado(x, y, 1)); }
    public double perimetro() { return 2 * (longitud() + anchura()); }
    public double area() { return longitud() * anchura(); }
    public boolean esCuadrado() { return Math.abs(longitud() - anchura()) < EPS; }
}
