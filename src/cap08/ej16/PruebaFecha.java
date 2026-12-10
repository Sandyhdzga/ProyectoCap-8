package cap08.ej16;

public class PruebaFecha {
    public static void main(String[] args) {
        mostrar("Fecha(6, 15, 1992)       ", new Fecha(6, 15, 1992));
        mostrar("Fecha(\"Junio\", 15, 1992)", new Fecha("Junio", 15, 1992));
        mostrar("Fecha(167, 1992)         ", new Fecha(167, 1992));
        mostrar("Fecha(\"diciembre\", 31, 2023)", new Fecha("diciembre", 31, 2023));
        mostrar("Fecha(365, 2023)         ", new Fecha(365, 2023));
        mostrar("Fecha(366, 2024)         ", new Fecha(366, 2024));
        try { new Fecha(366, 2023); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void mostrar(String origen, Fecha f) {
        System.out.printf("%s -> %s | %s | %s%n", origen,
                f.aStringMMDDAAAA(), f.aStringMesDiaAnio(), f.aStringDDDAAAA());
    }
}
