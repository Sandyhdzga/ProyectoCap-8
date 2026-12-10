package cap12;

import java.awt.Color;
import java.util.Random;

/** Ejercicio 12.29 - Cada una de las 20 figuras usa un color tomado al azar de los 13 Color predefinidos. */
public class Ej29ColoresAleatorios extends Ej28SeleccionFiguras {
    private static final Color[] PREDEFINIDOS = { Color.BLACK, Color.BLUE, Color.CYAN, Color.DARK_GRAY,
            Color.GRAY, Color.GREEN, Color.LIGHT_GRAY, Color.MAGENTA, Color.ORANGE, Color.PINK,
            Color.RED, Color.WHITE, Color.YELLOW };

    @Override
    protected Color elegirColor(Random azar) { return PREDEFINIDOS[azar.nextInt(PREDEFINIDOS.length)]; }

    public static void main(String[] args) {
        Ventana.mostrar("12.29 Colores aleatorios", new Ej29ColoresAleatorios(), 520, 440);
    }
}
