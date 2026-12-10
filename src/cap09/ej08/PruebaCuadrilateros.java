package cap09.ej08;

public class PruebaCuadrilateros {
    public static void main(String[] args) {
        Cuadrilatero cuadrilatero = new Cuadrilatero(new Punto(0, 0), new Punto(4, 1), new Punto(5, 5), new Punto(1, 4));
        Trapezoide trapezoide = new Trapezoide(new Punto(0, 0), new Punto(6, 0), new Punto(4, 3), new Punto(2, 3));
        Paralelogramo paralelogramo = new Paralelogramo(new Punto(0, 0), new Punto(5, 0), new Punto(7, 3), new Punto(2, 3));
        Rectangulo rectangulo = new Rectangulo(new Punto(0, 0), new Punto(6, 0), new Punto(6, 4), new Punto(0, 4));
        Cuadrado cuadrado = new Cuadrado(new Punto(0, 0), new Punto(3, 0), new Punto(3, 3), new Punto(0, 3));

        System.out.printf("Cuadrilatero  %s  perimetro=%.2f%n", cuadrilatero, cuadrilatero.perimetro());

        // Polimorfismo: cada objeto es un Trapezoide (o subclase) y calcula su propia area
        Trapezoide[] figuras = { trapezoide, paralelogramo, rectangulo, cuadrado };
        String[] nombres = { "Trapezoide", "Paralelogramo", "Rectangulo", "Cuadrado" };
        for (int i = 0; i < figuras.length; i++)
            System.out.printf("%-13s %s  perimetro=%.2f  area=%.2f%n",
                    nombres[i], figuras[i], figuras[i].perimetro(), figuras[i].area());

        try { new Cuadrado(new Punto(0, 0), new Punto(6, 0), new Punto(6, 4), new Punto(0, 4)); }
        catch (IllegalArgumentException e) { System.out.println("Rechazado: " + e.getMessage()); }
    }
}
