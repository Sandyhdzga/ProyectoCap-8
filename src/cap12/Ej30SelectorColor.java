package cap12;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import java.awt.Color;

/** Ejercicio 12.30 - El usuario elige el color de las figuras con un cuadro de diálogo JColorChooser. */
public class Ej30SelectorColor extends Ej28SeleccionFiguras {
    public Ej30SelectorColor() {
        JButton elegir = new JButton("Elegir color...");
        elegir.addActionListener(e -> {
            Color nuevo = JColorChooser.showDialog(this, "Seleccione el color de las figuras", colorFijo);
            if (nuevo != null) {
                colorFijo = nuevo;
                lienzo.repaint();
            }
        });
        controles.add(elegir);
    }

    public static void main(String[] args) {
        Ventana.mostrar("12.30 JColorChooser", new Ej30SelectorColor(), 560, 440);
    }
}
