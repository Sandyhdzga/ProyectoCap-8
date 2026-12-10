package cap08.ej09;

/** Ejercicio 8.9 - Los métodos establecer devuelven boolean (true = valor válido). */
public class Tiempo2 {
    private int hora;
    private int minuto;
    private int segundo;

    public Tiempo2() { }

    public boolean establecerTiempo(int hora, int minuto, int segundo) {
        if (hora < 0 || hora >= 24 || minuto < 0 || minuto >= 60 || segundo < 0 || segundo >= 60)
            return false;
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
        return true;
    }

    public boolean establecerHora(int hora) {
        if (hora < 0 || hora >= 24) return false;
        this.hora = hora;
        return true;
    }

    public boolean establecerMinuto(int minuto) {
        if (minuto < 0 || minuto >= 60) return false;
        this.minuto = minuto;
        return true;
    }

    public boolean establecerSegundo(int segundo) {
        if (segundo < 0 || segundo >= 60) return false;
        this.segundo = segundo;
        return true;
    }

    public int obtenerHora() { return hora; }
    public int obtenerMinuto() { return minuto; }
    public int obtenerSegundo() { return segundo; }

    public String aStringUniversal() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}
