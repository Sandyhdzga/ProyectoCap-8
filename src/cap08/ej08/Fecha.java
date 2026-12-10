package cap08.ej08;

/** Ejercicio 8.8 - Fecha con validación de mes, día y año, y método siguienteDia. */
public class Fecha {
    private int mes;
    private int dia;
    private int anio;

    private static final int[] DIAS_POR_MES = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

    public Fecha(int mes, int dia, int anio) {
        if (anio < 1)
            throw new IllegalArgumentException("anio (" + anio + ") debe ser >= 1");
        if (mes < 1 || mes > 12)
            throw new IllegalArgumentException("mes (" + mes + ") debe estar entre 1 y 12");
        if (dia < 1 || dia > diasEnMes(mes, anio))
            throw new IllegalArgumentException("dia (" + dia + ") fuera de rango para el mes y anio especificados");
        this.mes = mes;
        this.dia = dia;
        this.anio = anio;
    }

    public static boolean esBisiesto(int anio) {
        return (anio % 400 == 0) || (anio % 4 == 0 && anio % 100 != 0);
    }

    public static int diasEnMes(int mes, int anio) {
        return (mes == 2 && esBisiesto(anio)) ? 29 : DIAS_POR_MES[mes];
    }

    public void siguienteDia() {
        if (dia < diasEnMes(mes, anio)) {
            dia++;
        } else {
            dia = 1;
            if (mes < 12) {
                mes++;
            } else {
                mes = 1;
                anio++;
            }
        }
    }

    public int obtenerMes() { return mes; }
    public int obtenerDia() { return dia; }
    public int obtenerAnio() { return anio; }

    @Override
    public String toString() { return String.format("%d/%d/%d", mes, dia, anio); }
}
