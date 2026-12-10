package cap08.ej11;

public class PruebaLuzSemaforo {
    public static void main(String[] args) {
        System.out.println("Luz        Duracion (s)");
        for (LuzSemaforo luz : LuzSemaforo.values())
            System.out.printf("%-10s %d%n", luz, luz.obtenerDuracion());
    }
}
