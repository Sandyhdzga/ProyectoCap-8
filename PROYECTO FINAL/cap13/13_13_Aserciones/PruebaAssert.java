// Fig. 13.9: PruebaAssert.java
// Uso de assert para verificar que un valor absoluto sea positivo
import java.util.Scanner;

public class PruebaAssert
{
    public static void main( String args[] )
    {
        Scanner entrada = new Scanner( System.in );

        System.out.print( "Escriba un numero entre 0 y 10: " );
        int numero = entrada.nextInt();

        // asegura que el valor absoluto sea >= 0
        assert ( numero >= 0 && numero <= 10 ) : "numero incorrecto: " + numero;

        System.out.printf( "Usted escribio %d\n", numero );
    } // fin de main
} // fin de la clase PruebaAssert
