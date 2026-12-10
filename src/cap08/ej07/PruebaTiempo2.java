package cap08.ej07;

public class PruebaTiempo2 {
    public static void main(String[] args) {
        Tiempo2 t = new Tiempo2(10, 30, 59);
        System.out.println("Inicial:                  " + t.aStringEstandar());
        t.tictac();
        System.out.println("tictac (cambia minuto):   " + t.aStringEstandar());

        t = new Tiempo2(10, 59, 30);
        t.incrementarMinuto();
        System.out.println("incrementarMinuto (hora): " + t.aStringEstandar());

        t = new Tiempo2(10, 20, 30);
        t.incrementarHora();
        System.out.println("incrementarHora:          " + t.aStringEstandar());

        t = new Tiempo2(23, 59, 59);
        System.out.println("Inicial:                  " + t.aStringEstandar());
        t.tictac();
        System.out.println("tictac (siguiente dia):   " + t.aStringEstandar());

        t = new Tiempo2(11, 59, 59);
        t.tictac();
        System.out.println("11:59:59 AM + 1 s =       " + t.aStringEstandar());
    }
}
