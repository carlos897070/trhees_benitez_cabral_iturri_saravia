package main;

import javax.swing.SwingUtilities;
import model.Puntaje;
import model.Tablero;
import view.VistaPrincipal;
import bridge.Presenter;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            // 1. Instanciamos las clases del Modelo
            Tablero tablero = new Tablero();
            Puntaje puntaje = new Puntaje();

            // 2. Instanciamos la Vista Principal
            VistaPrincipal vista = new VistaPrincipal();

            // 3. Instanciamos el Presenter (conecta Modelo y Vista)
            Presenter presenter = new Presenter(tablero, puntaje, vista);

            // 4. Mostramos la ventana
            vista.getFrame().setVisible(true);
        });
    }
}