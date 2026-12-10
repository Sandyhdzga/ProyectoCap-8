package cap08.ej15;

/** Ejercicio 8.15 - Conjunto de enteros de 0 a 100 representado con un arreglo boolean. */
public class ConjuntoEnteros {
    private static final int TAMANIO = 101;
    private final boolean[] a = new boolean[TAMANIO];

    public ConjuntoEnteros() { }  // conjunto vacío

    public ConjuntoEnteros(int... elementos) {
        for (int e : elementos) insertarElemento(e);
    }

    public ConjuntoEnteros union(ConjuntoEnteros otro) {
        ConjuntoEnteros r = new ConjuntoEnteros();
        for (int i = 0; i < TAMANIO; i++) r.a[i] = a[i] || otro.a[i];
        return r;
    }

    public ConjuntoEnteros interseccion(ConjuntoEnteros otro) {
        ConjuntoEnteros r = new ConjuntoEnteros();
        for (int i = 0; i < TAMANIO; i++) r.a[i] = a[i] && otro.a[i];
        return r;
    }

    public void insertarElemento(int k) {
        validar(k);
        a[k] = true;
    }

    public void eliminarElemento(int m) {
        validar(m);
        a[m] = false;
    }

    public String aStringConjunto() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < TAMANIO; i++)
            if (a[i]) sb.append(i).append(' ');
        return sb.length() == 0 ? "---" : sb.toString().trim();
    }

    public boolean esIgualA(ConjuntoEnteros otro) {
        for (int i = 0; i < TAMANIO; i++)
            if (a[i] != otro.a[i]) return false;
        return true;
    }

    private static void validar(int n) {
        if (n < 0 || n > 100) throw new IllegalArgumentException("El entero " + n + " esta fuera del rango 0-100");
    }
}
