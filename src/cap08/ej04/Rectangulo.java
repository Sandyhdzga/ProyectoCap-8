package cap08.ej04;

/** Ejercicio 8.4 - Clase Rectangulo (longitud y anchura entre 0.0 y 20.0, exclusivos). */
public class Rectangulo {
    private double longitud = 1.0;
    private double anchura = 1.0;

    public Rectangulo() { }

    public Rectangulo(double longitud, double anchura) {
        establecerLongitud(longitud);
        establecerAnchura(anchura);
    }

    public void establecerLongitud(double longitud) {
        if (longitud > 0.0 && longitud < 20.0)
            this.longitud = longitud;
        else
            throw new IllegalArgumentException("longitud debe ser > 0.0 y < 20.0");
    }

    public void establecerAnchura(double anchura) {
        if (anchura > 0.0 && anchura < 20.0)
            this.anchura = anchura;
        else
            throw new IllegalArgumentException("anchura debe ser > 0.0 y < 20.0");
    }

    public double obtenerLongitud() { return longitud; }
    public double obtenerAnchura() { return anchura; }
    public double perimetro() { return 2 * (longitud + anchura); }
    public double area() { return longitud * anchura; }

    @Override
    public String toString() {
        return String.format("Rectangulo[longitud=%.2f, anchura=%.2f]", longitud, anchura);
    }
}
