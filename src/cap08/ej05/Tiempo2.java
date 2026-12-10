package cap08.ej05;

/**
 * Ejercicio 8.5 - Tiempo2 con representación interna distinta:
 * un solo entero con los segundos transcurridos desde la medianoche.
 * La interfaz public es idéntica a la de la figura 8.5.
 */
public class Tiempo2 {
    private int segundosDesdeMedianoche; // 0 .. 86399

    public Tiempo2() { this(0, 0, 0); }
    public Tiempo2(int hora) { this(hora, 0, 0); }
    public Tiempo2(int hora, int minuto) { this(hora, minuto, 0); }
    public Tiempo2(int hora, int minuto, int segundo) { establecerTiempo(hora, minuto, segundo); }
    public Tiempo2(Tiempo2 tiempo) {
        this(tiempo.obtenerHora(), tiempo.obtenerMinuto(), tiempo.obtenerSegundo());
    }

    public void establecerTiempo(int hora, int minuto, int segundo) {
        if (hora < 0 || hora >= 24 || minuto < 0 || minuto >= 60 || segundo < 0 || segundo >= 60)
            throw new IllegalArgumentException("hora, minuto y/o segundo estaba fuera de rango");
        segundosDesdeMedianoche = hora * 3600 + minuto * 60 + segundo;
    }

    public void establecerHora(int hora) {
        if (hora < 0 || hora >= 24)
            throw new IllegalArgumentException("hora debe estar entre 0 y 23");
        establecerTiempo(hora, obtenerMinuto(), obtenerSegundo());
    }

    public void establecerMinuto(int minuto) {
        if (minuto < 0 || minuto >= 60)
            throw new IllegalArgumentException("minuto debe estar entre 0 y 59");
        establecerTiempo(obtenerHora(), minuto, obtenerSegundo());
    }

    public void establecerSegundo(int segundo) {
        if (segundo < 0 || segundo >= 60)
            throw new IllegalArgumentException("segundo debe estar entre 0 y 59");
        establecerTiempo(obtenerHora(), obtenerMinuto(), segundo);
    }

    public int obtenerHora() { return segundosDesdeMedianoche / 3600; }
    public int obtenerMinuto() { return (segundosDesdeMedianoche % 3600) / 60; }
    public int obtenerSegundo() { return segundosDesdeMedianoche % 60; }

    public String aStringUniversal() {
        return String.format("%02d:%02d:%02d", obtenerHora(), obtenerMinuto(), obtenerSegundo());
    }

    public String aStringEstandar() {
        int h = obtenerHora();
        return String.format("%d:%02d:%02d %s", (h == 0 || h == 12) ? 12 : h % 12,
                obtenerMinuto(), obtenerSegundo(), (h < 12 ? "AM" : "PM"));
    }
}
