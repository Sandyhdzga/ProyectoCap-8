package cap08.ej09;

public class PruebaTiempo2 {
    public static void main(String[] args) {
        Tiempo2 t = new Tiempo2();
        probar("establecerHora(13)", t.establecerHora(13));
        probar("establecerHora(25)", t.establecerHora(25));
        probar("establecerMinuto(45)", t.establecerMinuto(45));
        probar("establecerMinuto(-1)", t.establecerMinuto(-1));
        probar("establecerSegundo(60)", t.establecerSegundo(60));
        probar("establecerSegundo(30)", t.establecerSegundo(30));
        probar("establecerTiempo(23, 59, 59)", t.establecerTiempo(23, 59, 59));
        probar("establecerTiempo(24, 0, 0)", t.establecerTiempo(24, 0, 0));
        System.out.println("Tiempo final (universal): " + t.aStringUniversal());
    }

    private static void probar(String llamada, boolean ok) {
        System.out.printf("%-32s -> %s%n", llamada, ok ? "valido" : "ERROR: valor invalido, no se modifico");
    }
}
