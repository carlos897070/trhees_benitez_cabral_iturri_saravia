package bridge;

import model.Tablero;

import view.InterfazVista;

public class Observador {

    private InterfazVista vista;

    public Observador(InterfazVista vista) {
        this.vista = vista;
    }

    // Se ejecuta tras un movimiento válido para redibujar el tablero
    public void actualizarInterfaz() {
        if (vista != null) {
            vista.actualizarInterfaz();
        }
    }

    // Se ejecuta al detectar Game Over, enviando el puntaje final
    public void notificarGameOver(int puntajeFinal) {
        if (vista != null) {
            vista.notificarGameOver(puntajeFinal);
        }
    }
}