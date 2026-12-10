package cap08.ej06;

/** Ejercicio 8.6 - Cuenta de ahorros con tasa de interés anual compartida (static). */
public class CuentaDeAhorros {
    private static double tasaInteresAnual; // compartida por todas las cuentas
    private double saldoAhorros;

    public CuentaDeAhorros(double saldoAhorros) { this.saldoAhorros = saldoAhorros; }

    public void calcularInteresMensual() {
        saldoAhorros += saldoAhorros * tasaInteresAnual / 12;
    }

    public static void modificarTasaInteres(double nuevaTasa) { tasaInteresAnual = nuevaTasa; }

    public double obtenerSaldoAhorros() { return saldoAhorros; }
}
