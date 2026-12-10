package cap08.ej18;

/**
 * Ejercicio 8.18 - Enteros no negativos de hasta 40 dígitos, guardados en un arreglo.
 * digitos[0] es el dígito menos significativo (unidades).
 */
public class EnteroEnorme {
    public static final int MAX_DIGITOS = 40;
    private final int[] digitos = new int[MAX_DIGITOS];

    public EnteroEnorme() { }

    public EnteroEnorme(String texto) { entrada(texto); }

    /** Lee un entero a partir de una cadena de dígitos. */
    public void entrada(String texto) {
        texto = texto.trim();
        if (texto.isEmpty() || texto.length() > MAX_DIGITOS)
            throw new IllegalArgumentException("Debe tener de 1 a " + MAX_DIGITOS + " digitos");
        int[] nuevo = new int[MAX_DIGITOS];
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(texto.length() - 1 - i);
            if (c < '0' || c > '9') throw new IllegalArgumentException("Caracter no valido: " + c);
            nuevo[i] = c - '0';
        }
        System.arraycopy(nuevo, 0, digitos, 0, MAX_DIGITOS);
    }

    /** Devuelve el número sin ceros a la izquierda. */
    public String salida() {
        int i = MAX_DIGITOS - 1;
        while (i > 0 && digitos[i] == 0) i--;
        StringBuilder sb = new StringBuilder();
        for (; i >= 0; i--) sb.append(digitos[i]);
        return sb.toString();
    }

    @Override
    public String toString() { return salida(); }

    public EnteroEnorme sumar(EnteroEnorme o) {
        EnteroEnorme r = new EnteroEnorme();
        int acarreo = 0;
        for (int i = 0; i < MAX_DIGITOS; i++) {
            int s = digitos[i] + o.digitos[i] + acarreo;
            r.digitos[i] = s % 10;
            acarreo = s / 10;
        }
        if (acarreo != 0) throw new ArithmeticException("Desbordamiento: el resultado excede 40 digitos");
        return r;
    }

    /** this - o; el resultado debe ser >= 0. */
    public EnteroEnorme restar(EnteroEnorme o) {
        if (esMenorQue(o)) throw new ArithmeticException("El resultado seria negativo");
        EnteroEnorme r = new EnteroEnorme();
        int prestamo = 0;
        for (int i = 0; i < MAX_DIGITOS; i++) {
            int d = digitos[i] - o.digitos[i] - prestamo;
            if (d < 0) { d += 10; prestamo = 1; } else prestamo = 0;
            r.digitos[i] = d;
        }
        return r;
    }

    public EnteroEnorme multiplicar(EnteroEnorme o) {
        int[] tmp = new int[2 * MAX_DIGITOS];
        for (int i = 0; i < MAX_DIGITOS; i++)
            for (int j = 0; j < MAX_DIGITOS; j++)
                tmp[i + j] += digitos[i] * o.digitos[j];
        EnteroEnorme r = new EnteroEnorme();
        int acarreo = 0;
        for (int k = 0; k < tmp.length; k++) {
            int v = tmp[k] + acarreo;
            acarreo = v / 10;
            if (k < MAX_DIGITOS) r.digitos[k] = v % 10;
            else if (v % 10 != 0) throw new ArithmeticException("Desbordamiento: el resultado excede 40 digitos");
        }
        if (acarreo != 0) throw new ArithmeticException("Desbordamiento: el resultado excede 40 digitos");
        return r;
    }

    /** Cociente entero (división larga). */
    public EnteroEnorme dividir(EnteroEnorme o) { return dividirCompleto(o)[0]; }

    /** Residuo de la división entera. */
    public EnteroEnorme residuo(EnteroEnorme o) { return dividirCompleto(o)[1]; }

    private EnteroEnorme[] dividirCompleto(EnteroEnorme o) {
        if (o.esCero()) throw new ArithmeticException("Division entre cero");
        EnteroEnorme cociente = new EnteroEnorme();
        EnteroEnorme resto = new EnteroEnorme();
        for (int i = MAX_DIGITOS - 1; i >= 0; i--) {
            // resto = resto * 10 + digito (no desborda: resto < o <= 10^40 - 1)
            for (int k = MAX_DIGITOS - 1; k > 0; k--) resto.digitos[k] = resto.digitos[k - 1];
            resto.digitos[0] = digitos[i];
            int veces = 0;
            while (resto.esMayorOIgualA(o)) {
                resto = resto.restar(o);
                veces++;
            }
            cociente.digitos[i] = veces;
        }
        return new EnteroEnorme[] { cociente, resto };
    }

    public boolean esCero() {
        for (int d : digitos) if (d != 0) return false;
        return true;
    }

    private int comparar(EnteroEnorme o) {
        for (int i = MAX_DIGITOS - 1; i >= 0; i--)
            if (digitos[i] != o.digitos[i]) return digitos[i] < o.digitos[i] ? -1 : 1;
        return 0;
    }

    public boolean esIgualA(EnteroEnorme o) { return comparar(o) == 0; }
    public boolean noEsIgualA(EnteroEnorme o) { return comparar(o) != 0; }
    public boolean esMayorQue(EnteroEnorme o) { return comparar(o) > 0; }
    public boolean esMenorQue(EnteroEnorme o) { return comparar(o) < 0; }
    public boolean esMayorOIgualA(EnteroEnorme o) { return comparar(o) >= 0; }
    public boolean esMenorOIgualA(EnteroEnorme o) { return comparar(o) <= 0; }
}
