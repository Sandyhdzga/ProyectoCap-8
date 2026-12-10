package cap08.ej17;

public class PruebaRacional {
    public static void main(String[] args) {
        Racional a = new Racional(2, 4);
        Racional b = new Racional(3, 5);
        System.out.println("2/4 se almacena como " + a);
        System.out.println("sin argumentos      = " + new Racional());
        System.out.println("6/-8 se almacena como " + new Racional(6, -8));
        System.out.printf("a = %s (%s)   b = %s (%s)%n", a, a.aStringDecimal(4), b, b.aStringDecimal(4));
        System.out.println("a + b = " + a.sumar(b));
        System.out.println("a - b = " + a.restar(b));
        System.out.println("a * b = " + a.multiplicar(b));
        System.out.println("a / b = " + a.dividir(b) + " = " + a.dividir(b).aStringDecimal(6));
        try { a.dividir(new Racional()); }
        catch (ArithmeticException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
