package cap08.ej05;

/** Misma prueba que la figura 8.6: el cliente no nota el cambio de representación interna. */
public class PruebaTiempo2 {
    public static void main(String[] args) {
        Tiempo2 t1 = new Tiempo2();
        Tiempo2 t2 = new Tiempo2(2);
        Tiempo2 t3 = new Tiempo2(21, 34);
        Tiempo2 t4 = new Tiempo2(12, 25, 42);
        Tiempo2 t5 = new Tiempo2(t4);

        mostrar("t1: todos los argumentos predeterminados", t1);
        mostrar("t2: se especifico hora; minuto y segundo predeterminados", t2);
        mostrar("t3: se especificaron hora y minuto; segundo predeterminado", t3);
        mostrar("t4: se especificaron hora, minuto y segundo", t4);
        mostrar("t5: objeto Tiempo2 t4 especificado", t5);

        try {
            new Tiempo2(27, 74, 99);
        } catch (IllegalArgumentException e) {
            System.out.printf("%nExcepcion al inicializar t6: %s%n", e.getMessage());
        }
    }

    private static void mostrar(String titulo, Tiempo2 t) {
        System.out.printf("%s%n   %s%n   %s%n", titulo, t.aStringUniversal(), t.aStringEstandar());
    }
}
