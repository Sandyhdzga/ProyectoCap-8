// Fig. 13.5: UsoDeExcepciones.java
// Demostración del mecanismo de manejo de excepciones
// try...catch...finally.

public class UsoDeExcepciones
{
    public static void main( String args[] )
    {
        try
        {
            lanzaExcepcion(); //llama al método lanzaExcepcion
        } // fin de try
        catch ( Exception excepcion ) // excepción lanzada por lanzaExcepcion
        {
            System.err.println( "La excepcion se manejo en main" );
        } // fin de catch

        noLanzaExcepcion();
    } // fin de main

    // demuestra los bloques try...catch...finally
    public static void lanzaExcepcion() throws Exception
    {
        try // lanza una excepción y la atrapa de inmediato
        {
            System.out.println( "Metodo lanzaExcepcion" );
            throw new Exception(); // genera la excepción
        } // fin de try
        catch ( Exception excepcion ) // atrapa la excepción lanzada en el bloque try
        {
            System.err.println(
                "La excepcion se manejo en el metodo lanzaExcepcion" );
            throw excepcion; // vuelve a lanzar para procesarla más adelante

            // no se llegaría al código que se coloque aquí, la excepción se vuelve a lanzar en el bloque catch

        } // fin de catch
        finally // se ejecuta sin importar lo que ocurra en los bloques try...catch
        {
            System.err.println( "Se ejecuto finally en lanzaExcepcion" );
        } // fin de finally

        // no se llega al código que se coloque aquí, la excepción se vuelve a lanzar en el bloque catch

    } // fin del método lanzaExcepcion

    // demuestra el uso de finally cuando no ocurre una excepción
    public static void noLanzaExcepcion()
    {
        try // el bloque try no lanza una excepción
        {
            System.out.println( "Metodo noLanzaExcepcion" );
        } // fin de try
        catch ( Exception excepcion ) // no se ejecuta
        {
            System.err.println( excepcion );
        } // fin de catch
        finally // se ejecuta sin importar lo que ocurra en los bloques try...catch
        {
            System.err.println(
                "Se ejecuto Finally en noLanzaExcepcion" );
        } // fin de bloque finally

        System.out.println( "Fin del metodo noLanzaExcepcion" );
    } // fin del método noLanzaExcepcion
} // fin de la clase UsoDeExcepciones
