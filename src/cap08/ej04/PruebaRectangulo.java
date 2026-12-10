package cap08.ej04;

public class PruebaRectangulo {
    public static void main(String[] args) {
        Rectangulo r = new Rectangulo();
        System.out.printf("Predeterminado: %s  perimetro=%.2f  area=%.2f%n", r, r.perimetro(), r.area());

        r.establecerLongitud(12.5);
        r.establecerAnchura(4.0);
        System.out.printf("Modificado:     %s  perimetro=%.2f  area=%.2f%n", r, r.perimetro(), r.area());

        double[][] invalidos = { {0.0, 5}, {20.0, 5}, {5, -3}, {5, 25} };
        for (double[] v : invalidos) {
            try {
                new Rectangulo(v[0], v[1]);
            } catch (IllegalArgumentException e) {
                System.out.printf("Rechazado (%.1f, %.1f): %s%n", v[0], v[1], e.getMessage());
            }
        }
    }
}
