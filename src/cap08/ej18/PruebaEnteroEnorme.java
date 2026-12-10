package cap08.ej18;

public class PruebaEnteroEnorme {
    public static void main(String[] args) {
        EnteroEnorme a = new EnteroEnorme("123456789012345678901234567890");
        EnteroEnorme b = new EnteroEnorme("987654321098765432109876543210");
        EnteroEnorme c = new EnteroEnorme("12345");
        EnteroEnorme d = new EnteroEnorme("97");
        EnteroEnorme cero = new EnteroEnorme("0");

        System.out.println("a = " + a.salida());
        System.out.println("b = " + b.salida());
        System.out.println("a + b = " + a.sumar(b));
        System.out.println("b - a = " + b.restar(a));
        System.out.printf("a == b: %b, a != b: %b, a > b: %b, a < b: %b, a >= b: %b, a <= b: %b%n",
                a.esIgualA(b), a.noEsIgualA(b), a.esMayorQue(b), a.esMenorQue(b),
                a.esMayorOIgualA(b), a.esMenorOIgualA(b));
        System.out.printf("esCero(0): %b, esCero(a): %b%n", cero.esCero(), a.esCero());
        System.out.println("12345 * 97 = " + c.multiplicar(d));
        System.out.println("12345 / 97 = " + c.dividir(d) + "  residuo " + c.residuo(d));
        System.out.println("b / 12345 = " + b.dividir(c) + "  residuo " + b.residuo(c));
        try { a.restar(b); }
        catch (ArithmeticException e) { System.out.println("a - b: " + e.getMessage()); }
        try { new EnteroEnorme("9".repeat(40)).sumar(new EnteroEnorme("1")); }
        catch (ArithmeticException e) { System.out.println("99..9 + 1: " + e.getMessage()); }
    }
}
