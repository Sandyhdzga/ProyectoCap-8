package cap08.ej08;

public class PruebaFecha {
    public static void main(String[] args) {
        System.out.println("a) Cambio de mes (30/1/2024 -> 3/2/2024):");
        Fecha f = new Fecha(1, 30, 2024);
        for (int i = 0; i < 5; i++) { System.out.println("   " + f); f.siguienteDia(); }

        System.out.println("b) Cambio de anio (29/12/2025 -> 2/1/2026):");
        f = new Fecha(12, 29, 2025);
        for (int i = 0; i < 5; i++) { System.out.println("   " + f); f.siguienteDia(); }

        System.out.println("Anio bisiesto (27/2/2024 y 27/2/2023):");
        for (int anio : new int[] { 2024, 2023 }) {
            f = new Fecha(2, 27, anio);
            for (int i = 0; i < 4; i++) { System.out.println("   " + f); f.siguienteDia(); }
        }

        System.out.println("Validaciones:");
        int[][] malos = { {13, 1, 2024}, {2, 30, 2024}, {4, 31, 2024}, {1, 1, 0} };
        for (int[] m : malos) {
            try { new Fecha(m[0], m[1], m[2]); }
            catch (IllegalArgumentException e) { System.out.println("   Rechazada: " + e.getMessage()); }
        }
    }
}
