package cap12;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;

/** Utilidad común: muestra un componente dentro de un JFrame. */
public final class Ventana {
    private Ventana() { }

    public static void mostrar(String titulo, JComponent contenido, int ancho, int alto) {
        SwingUtilities.invokeLater(() -> {
            JFrame marco = new JFrame(titulo);
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            contenido.setPreferredSize(new Dimension(ancho, alto));
            marco.add(contenido);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
