package presenter;

import model.Puntaje;
import model.Tablero;
import view.PrincipalWindow;

public class Presenter {

    private Tablero tablero;
    private Puntaje puntaje;
    private PrincipalWindow vista;

    public Presenter(Tablero tablero, Puntaje puntaje, PrincipalWindow vista) {
        this.tablero = tablero;
        this.puntaje = puntaje;
        this.vista = vista;
        
        iniciarJuego();
    }

    public void iniciarJuego() {
        vista.mostrarMensajeEstado("¡Jugando!");
        actualizarTodaLaVista();
    }

    public void procesarMovimiento(int keyCode) {
        if (tablero.esGameOver()) {
            vista.mostrarMensajeEstado("¡Game Over!");
            return;
        }

        boolean seMovio = false;

        // Flecha Arriba (38) o W (87)
        if (keyCode == 38 || keyCode == 87) {
            seMovio = tablero.moverArriba();
        } 
        // Flecha Abajo (40) o S (83)
        else if (keyCode == 40 || keyCode == 83) {
            seMovio = tablero.moverAbajo();
        } 
        // Flecha Izquierda (37) o A (65)
        else if (keyCode == 37 || keyCode == 65) {
            seMovio = tablero.moverIzquierda();
        } 
        // Flecha Derecha (39) o D (68)
        else if (keyCode == 39 || keyCode == 68) {
            seMovio = tablero.moverDerecha();
        }

        if (seMovio) {
            actualizarTodaLaVista();

            if (tablero.esGameOver()) {
                vista.mostrarMensajeEstado("¡Juego Terminado!");
            }
        }
    }

    public void actualizarTodaLaVista() {
        for (int f = 0; f < 4; f++) {
            for (int c = 0; c < 4; c++) {
                vista.actualizarCasilla(f, c, tablero.obtenerValor(f, c));
            }
        }

        puntaje.calcularPuntaje(tablero);
        vista.actualizarPuntaje(puntaje.getPuntos());

        vista.actualizarSiguienteFicha(tablero.getSiguienteFicha());
    }
}    