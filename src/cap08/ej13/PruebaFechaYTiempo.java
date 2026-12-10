package cap08.ej13;

public class PruebaFechaYTiempo {
    public static void main(String[] args) {
        FechaYTiempo ft = new FechaYTiempo(12, 31, 2025, 22, 30, 0);
        System.out.println("Inicial:        " + ft.aStringEstandar());
        ft.incrementarHora();
        System.out.println("+1 hora:        " + ft.aStringEstandar());
        ft.incrementarHora();
        System.out.println("+1 hora:        " + ft.aStringEstandar() + "   <- cambio de dia y de anio");
        System.out.println("Universal:      " + ft.aStringUniversal());

        ft = new FechaYTiempo(2, 28, 2024, 23, 59, 59);
        System.out.println("Inicial:        " + ft.aStringEstandar());
        ft.tictac();
        System.out.println("tictac:         " + ft.aStringEstandar() + "   <- 2024 es bisiesto");
    }
}
