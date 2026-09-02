package presenter;
import model.Puntaje;
import model.Tablero;

public class Controler {

    private Tablero tablero;
    private Observador vista;

    public Controler(Tablero tablero, Observador vista) {
        this.tablero = tablero;
        this.vista = vista;
    }

    // Procesa el movimiento generado por pulsar una tecla en la vista. 
    // y la direccion seria:  0: Arriba, 1: Abajo, 2: Izquierda, 3: Derecha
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
                return; // Si entra un valor que nada que ver, no hace nada
        }

        // Si hubo movimiento, redibujamos la vista y me fijo si termino la partida
        if (seMovio) {
            if (vista != null) {
                vista.actualizarInterfaz();
            }

            // Me fijo si ya es el fin de juego, osea sin espacios y sin movimientos posibles
            if (tablero.esGameOver()) {
                Puntaje p = new Puntaje(); // Calculo el puntaje final consumiendo la clase Puntaje
                p.calcularPuntaje(tablero);
                int puntajeFinal = p.getPuntos();

                if (vista != null) {
                    vista.notificarGameOver(puntajeFinal);
                }
            }
        }
    }
}