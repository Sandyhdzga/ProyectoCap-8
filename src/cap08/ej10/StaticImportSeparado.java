package cap08.ej10;

// Ejercicio 8.10 - Figura 8.14 reescrita con un import static por cada miembro de Math.
import static java.lang.Math.E;
import static java.lang.Math.ceil;
import static java.lang.Math.cos;
import static java.lang.Math.log;
import static java.lang.Math.sqrt;

public class StaticImportSeparado {
    public static void main(String[] args) {
        System.out.printf("sqrt( 900.0 ) = %.1f%n", sqrt(900.0));
        System.out.printf("ceil( -9.8 ) = %.1f%n", ceil(-9.8));
        System.out.printf("log( E ) = %.1f%n", log(E));
        System.out.printf("cos( 0.0 ) = %.1f%n", cos(0.0));
    }
}
