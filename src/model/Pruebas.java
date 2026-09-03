package model;

import view.PrincipalWindow;
import javax.swing.SwingUtilities;

public class Pruebas {

    public static void main(String[] args) {
        // Lanzamos la ventana principal para probar la interfaz visual y el fondo
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                PrincipalWindow.main(args);
            }
        });
    }
}