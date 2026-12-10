package cap08.ej06;

public class PruebaCuentaDeAhorros {
    public static void main(String[] args) {
        CuentaDeAhorros ahorrador1 = new CuentaDeAhorros(2000.00);
        CuentaDeAhorros ahorrador2 = new CuentaDeAhorros(3000.00);

        CuentaDeAhorros.modificarTasaInteres(0.04);
        ahorrador1.calcularInteresMensual();
        ahorrador2.calcularInteresMensual();
        System.out.println("Tasa 4%:");
        System.out.printf("  ahorrador1: $%.2f%n  ahorrador2: $%.2f%n",
                ahorrador1.obtenerSaldoAhorros(), ahorrador2.obtenerSaldoAhorros());

        CuentaDeAhorros.modificarTasaInteres(0.05);
        ahorrador1.calcularInteresMensual();
        ahorrador2.calcularInteresMensual();
        System.out.println("Tasa 5%:");
        System.out.printf("  ahorrador1: $%.2f%n  ahorrador2: $%.2f%n",
                ahorrador1.obtenerSaldoAhorros(), ahorrador2.obtenerSaldoAhorros());
    }
}
