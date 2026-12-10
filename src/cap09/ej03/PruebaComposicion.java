package cap09.ej03;

public class PruebaComposicion {
    public static void main(String[] args) {
        EmpleadoBaseMasComisionHerencia h = new EmpleadoBaseMasComisionHerencia(
                "Bob", "Lewis", "333-33-3333", 5000, .04, 300);
        EmpleadoBaseMasComisionComposicion c = new EmpleadoBaseMasComisionComposicion(
                "Bob", "Lewis", "333-33-3333", 5000, .04, 300);

        System.out.println("=== HERENCIA ===");
        System.out.println(h);
        System.out.printf("ingresos: $%.2f%n%n", h.ingresos());

        System.out.println("=== COMPOSICION ===");
        System.out.println(c);
        System.out.printf("ingresos: $%.2f%n%n", c.ingresos());

        c.establecerSalarioBase(1000);
        h.establecerSalarioBase(1000);
        System.out.printf("Nuevo salario base 1000 -> herencia $%.2f | composicion $%.2f%n",
                h.ingresos(), c.ingresos());
        System.out.println("Mismos ingresos: " + (h.ingresos() == c.ingresos()));

        // Diferencia clave: con herencia hay polimorfismo con la superclase; con composicion no.
        EmpleadoPorComision comoSuperclase = h;
        System.out.println("Herencia: se puede usar como EmpleadoPorComision -> ingresos $"
                + comoSuperclase.ingresos());
        // EmpleadoPorComision x = c;   // <- no compila: la composicion no establece "es un"
    }
}
