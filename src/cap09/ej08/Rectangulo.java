package cap09.ej08;

/** Rectángulo: paralelogramo con ángulos rectos. */
public class Rectangulo extends Paralelogramo {
    public Rectangulo(Punto p1, Punto p2, Punto p3, Punto p4) {
        super(p1, p2, p3, p4);
        if (Math.abs(punto(vector(0), vector(1))) > EPS)
            throw new IllegalArgumentException("Un rectangulo necesita angulos rectos");
    }

    @Override
    public double area() { return lado(0) * lado(1); }
}
