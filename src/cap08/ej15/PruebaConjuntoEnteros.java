package cap08.ej15;

public class PruebaConjuntoEnteros {
    public static void main(String[] args) {
        ConjuntoEnteros vacio = new ConjuntoEnteros();
        ConjuntoEnteros a = new ConjuntoEnteros(1, 2, 3, 10, 50, 100);
        ConjuntoEnteros b = new ConjuntoEnteros(2, 3, 4, 50, 99);

        System.out.println("vacio        = " + vacio.aStringConjunto());
        System.out.println("A            = " + a.aStringConjunto());
        System.out.println("B            = " + b.aStringConjunto());
        System.out.println("A union B    = " + a.union(b).aStringConjunto());
        System.out.println("A inter. B   = " + a.interseccion(b).aStringConjunto());
        System.out.println("A inter. {}  = " + a.interseccion(vacio).aStringConjunto());

        a.insertarElemento(77);
        System.out.println("A + 77       = " + a.aStringConjunto());
        a.eliminarElemento(1);
        System.out.println("A - 1        = " + a.aStringConjunto());

        ConjuntoEnteros c = new ConjuntoEnteros(2, 3, 4, 50, 99);
        System.out.println("B es igual a C (copia)? " + b.esIgualA(c));
        System.out.println("A es igual a B?         " + a.esIgualA(b));
        try { a.insertarElemento(101); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
