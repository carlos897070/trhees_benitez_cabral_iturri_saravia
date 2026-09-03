package bridge;

import model.Puntaje;
import model.Tablero;

public class Present {

    private Tablero tablero;
    private Observador vista;

    public Present(Tablero tablero, Observador vista) {
        this.tablero = tablero;
        this.vista = vista;
    }

    // Procesa el movimiento generado por pulsar una tecla en la vista. 
    // Dirección: 0: Arriba, 1: Abajo, 2: Izquierda, 3: Derecha
    public void procesarMovimiento(int direccion) {
        boolean seMovio = false;

        // Pedirle al tablero que intente mover
        switch (direccion) {
            case 0:
                seMovio = tablero.moverArriba();
                break;
            case 1:
                seMovio = tablero.moverAbajo();
                break;
            case 2:
                seMovio = tablero.moverIzquierda();
                break;
            case 3:
                seMovio = tablero.moverDerecha();
                break;
            default:
                return; // Si entra un valor inválido, no hace nada
        }

        // Si hubo movimiento, redibujamos la vista y revisamos si terminó la partida
        if (seMovio) {
            if (vista != null) {
                vista.actualizarInterfaz();
            }

            // Verificamos si es fin de juego (sin espacios y sin movimientos posibles)
            if (tablero.esGameOver()) {
                Puntaje p = new Puntaje();
                p.calcularPuntaje(tablero);
                int puntajeFinal = p.getPuntos();

                if (vista != null) {
                    vista.notificarGameOver(puntajeFinal);
                }
            }
        }
    }
}