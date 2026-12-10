package cap09.ej08;

/** Paralelogramo: ambos pares de lados opuestos son paralelos. */
public class Paralelogramo extends Trapezoide {
    public Paralelogramo(Punto p1, Punto p2, Punto p3, Punto p4) {
        super(p1, p2, p3, p4);
        if (!ladosParalelos(0, 2) || !ladosParalelos(1, 3))
            throw new IllegalArgumentException("Un paralelogramo necesita ambos pares de lados paralelos");
    }

    /** Área = base * altura. */
    @Override
    public double area() {
        double base = lado(0);
        double altura = Math.abs(producto(vector(0), vector(1))) / base;
        return base * altura;
    }
}
