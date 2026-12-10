package cap08.ej14;

public class PruebaRectangulo {
    public static void main(String[] args) {
        Rectangulo r = new Rectangulo(1, 1, 7, 1, 7, 4, 1, 4);
        mostrar("Rectangulo 6 x 3", r);
        mostrar("Cuadrado 5 x 5", new Rectangulo(2, 2, 7, 2, 7, 7, 2, 7));
        mostrar("Rectangulo inclinado", new Rectangulo(5, 1, 7, 3, 4, 6, 2, 4));

        double[][] malos = {
            { 1, 1, 7, 1, 7, 4, 2, 4 },    // trapecio
            { 1, 1, 25, 1, 25, 4, 1, 4 },  // fuera de 20.0
            { -1, 1, 7, 1, 7, 4, -1, 4 },  // fuera del primer cuadrante
        };
        for (double[] m : malos) {
            try {
                new Rectangulo(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7]);
            } catch (IllegalArgumentException e) {
                System.out.println("Rechazado: " + e.getMessage());
            }
        }
    }

    private static void mostrar(String titulo, Rectangulo r) {
        System.out.printf("%s: longitud=%.2f anchura=%.2f perimetro=%.2f area=%.2f esCuadrado=%b%n",
                titulo, r.longitud(), r.anchura(), r.perimetro(), r.area(), r.esCuadrado());
    }
}
