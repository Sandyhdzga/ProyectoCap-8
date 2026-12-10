package cap08.ej12;

public class PruebaComplejo {
    public static void main(String[] args) {
        Complejo a = new Complejo(9.5, 7.7);
        Complejo b = new Complejo(1.2, 3.1);
        Complejo cero = new Complejo();
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("sin argumentos = " + cero);
        System.out.println("a + b = " + a.sumar(b));
        System.out.println("a - b = " + a.restar(b));
    }
}
