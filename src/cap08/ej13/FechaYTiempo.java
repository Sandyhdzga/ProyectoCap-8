package cap08.ej13;

import cap08.ej08.Fecha;

/**
 * Ejercicio 8.13 - Combina el Tiempo2 mejorado (8.7) y la Fecha mejorada (8.8).
 * incrementarHora llama a siguienteDia cuando el tiempo pasa al siguiente día.
 */
public class FechaYTiempo {
    private final Fecha fecha;
    private int hora;
    private int minuto;
    private int segundo;

    public FechaYTiempo(int mes, int dia, int anio, int hora, int minuto, int segundo) {
        if (hora < 0 || hora >= 24 || minuto < 0 || minuto >= 60 || segundo < 0 || segundo >= 60)
            throw new IllegalArgumentException("hora, minuto y/o segundo estaba fuera de rango");
        this.fecha = new Fecha(mes, dia, anio);
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public void tictac() {
        segundo = (segundo + 1) % 60;
        if (segundo == 0) incrementarMinuto();
    }

    public void incrementarMinuto() {
        minuto = (minuto + 1) % 60;
        if (minuto == 0) incrementarHora();
    }

    public void incrementarHora() {
        hora = (hora + 1) % 24;
        if (hora == 0) fecha.siguienteDia();
    }

    public String aStringUniversal() {
        return String.format("%s %02d:%02d:%02d", fecha, hora, minuto, segundo);
    }

    public String aStringEstandar() {
        return String.format("%s %d:%02d:%02d %s", fecha, (hora == 0 || hora == 12) ? 12 : hora % 12,
                minuto, segundo, (hora < 12 ? "AM" : "PM"));
    }
}
