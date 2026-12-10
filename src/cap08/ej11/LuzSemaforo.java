package cap08.ej11;

/** Ejercicio 8.11 - enum con un parámetro: la duración (en segundos) de cada luz. */
public enum LuzSemaforo {
    ROJO(30), VERDE(25), AMARILLO(5);

    private final int duracion;

    LuzSemaforo(int duracion) { this.duracion = duracion; }

    public int obtenerDuracion() { return duracion; }
}
