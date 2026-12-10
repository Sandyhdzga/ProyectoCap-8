package cap08.ej16;

/** Ejercicio 8.16 - Fecha con tres formatos de salida y tres constructores sobrecargados. */
public class Fecha {
    private static final String[] MESES = { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" };
    private static final int[] DIAS = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

    private int mes;
    private int dia;
    private int anio;

    /** Formato MM/DD/AAAA: tres enteros. */
    public Fecha(int mes, int dia, int anio) {
        this.anio = anio;
        establecerMesYDia(mes, dia);
    }

    /** Formato "Junio 15, 1992": un String y dos enteros. */
    public Fecha(String nombreMes, int dia, int anio) {
        this.anio = anio;
        int m = 0;
        for (int i = 0; i < MESES.length; i++)
            if (MESES[i].equalsIgnoreCase(nombreMes)) m = i + 1;
        if (m == 0) throw new IllegalArgumentException("Mes desconocido: " + nombreMes);
        establecerMesYDia(m, dia);
    }

    /** Formato DDD AAAA: dos enteros, el primero es el día del año. */
    public Fecha(int diaDelAnio, int anio) {
        this.anio = anio;
        int maxDias = esBisiesto(anio) ? 366 : 365;
        if (diaDelAnio < 1 || diaDelAnio > maxDias)
            throw new IllegalArgumentException("Dia del anio fuera de rango: " + diaDelAnio);
        int restante = diaDelAnio, m = 1;
        while (restante > diasEnMes(m)) {
            restante -= diasEnMes(m);
            m++;
        }
        this.mes = m;
        this.dia = restante;
    }

    private void establecerMesYDia(int mes, int dia) {
        if (mes < 1 || mes > 12) throw new IllegalArgumentException("Mes invalido: " + mes);
        if (dia < 1 || dia > diasEnMes(mes)) throw new IllegalArgumentException("Dia invalido: " + dia);
        this.mes = mes;
        this.dia = dia;
    }

    private static boolean esBisiesto(int anio) {
        return (anio % 400 == 0) || (anio % 4 == 0 && anio % 100 != 0);
    }

    private int diasEnMes(int m) { return (m == 2 && esBisiesto(anio)) ? 29 : DIAS[m - 1]; }

    private int diaDelAnio() {
        int n = dia;
        for (int m = 1; m < mes; m++) n += diasEnMes(m);
        return n;
    }

    public String aStringMMDDAAAA() { return String.format("%02d/%02d/%04d", mes, dia, anio); }
    public String aStringMesDiaAnio() { return String.format("%s %d, %d", MESES[mes - 1], dia, anio); }
    public String aStringDDDAAAA() { return String.format("%03d %d", diaDelAnio(), anio); }
}
