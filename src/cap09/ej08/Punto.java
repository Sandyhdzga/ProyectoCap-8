package cap09.ej08;

/** Par de coordenadas x-y inmutable. */
public final class Punto {
    private final double x;
    private final double y;

    public Punto(double x, double y) { this.x = x; this.y = y; }

    public double obtenerX() { return x; }
    public double obtenerY() { return y; }

    public double distanciaA(Punto otro) { return Math.hypot(otro.x - x, otro.y - y); }

    @Override
    public String toString() { return String.format("(%.1f, %.1f)", x, y); }
}
