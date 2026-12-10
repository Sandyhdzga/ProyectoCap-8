package cap08.ej07;

/** Ejercicio 8.7 - Tiempo2 con tictac, incrementarMinuto e incrementarHora. */
public class Tiempo2 {
    private int hora;
    private int minuto;
    private int segundo;

    public Tiempo2() { this(0, 0, 0); }
    public Tiempo2(int hora) { this(hora, 0, 0); }
    public Tiempo2(int hora, int minuto) { this(hora, minuto, 0); }
    public Tiempo2(int hora, int minuto, int segundo) { establecerTiempo(hora, minuto, segundo); }
    public Tiempo2(Tiempo2 t) { this(t.hora, t.minuto, t.segundo); }

    public void establecerTiempo(int hora, int minuto, int segundo) {
        if (hora < 0 || hora >= 24 || minuto < 0 || minuto >= 60 || segundo < 0 || segundo >= 60)
            throw new IllegalArgumentException("hora, minuto y/o segundo estaba fuera de rango");
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public void establecerHora(int hora) {
        if (hora < 0 || hora >= 24) throw new IllegalArgumentException("hora fuera de rango");
        this.hora = hora;
    }
    public void establecerMinuto(int minuto) {
        if (minuto < 0 || minuto >= 60) throw new IllegalArgumentException("minuto fuera de rango");
        this.minuto = minuto;
    }
    public void establecerSegundo(int segundo) {
        if (segundo < 0 || segundo >= 60) throw new IllegalArgumentException("segundo fuera de rango");
        this.segundo = segundo;
    }

    public int obtenerHora() { return hora; }
    public int obtenerMinuto() { return minuto; }
    public int obtenerSegundo() { return segundo; }

    /** Incrementa el tiempo en un segundo, propagando el acarreo. */
    public void tictac() {
        segundo = (segundo + 1) % 60;
        if (segundo == 0) incrementarMinuto();
    }

    public void incrementarMinuto() {
        minuto = (minuto + 1) % 60;
        if (minuto == 0) incrementarHora();
    }

    public void incrementarHora() { hora = (hora + 1) % 24; }

    public String aStringUniversal() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public String aStringEstandar() {
        return String.format("%d:%02d:%02d %s", (hora == 0 || hora == 12) ? 12 : hora % 12,
                minuto, segundo, (hora < 12 ? "AM" : "PM"));
    }
}
