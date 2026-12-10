package cap09.ej08;

/** Cuadrado: rectángulo con los cuatro lados iguales. */
public class Cuadrado extends Rectangulo {
    public Cuadrado(Punto p1, Punto p2, Punto p3, Punto p4) {
        super(p1, p2, p3, p4);
        if (Math.abs(lado(0) - lado(1)) > EPS)
            throw new IllegalArgumentException("Un cuadrado necesita los cuatro lados iguales");
    }

    @Override
    public double area() { return lado(0) * lado(0); }
}
