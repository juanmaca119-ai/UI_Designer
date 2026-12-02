package app;

import controlador.ControladorEditor;
import modelo.ModeloArchivo;
import vista.Ejercicio1_2;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ModeloArchivo modelo = new ModeloArchivo();
            Ejercicio1_2 vista = new Ejercicio1_2();
            new ControladorEditor(modelo, vista);

            vista.setVisible(true);
        });
    }
}