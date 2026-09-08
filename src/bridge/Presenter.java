package bridge;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import model.Puntaje;
import model.Tablero;
import view.VistaPrincipal;

public class Presenter {

    private Tablero tablero;
    private Puntaje puntaje;
    private VistaPrincipal vista;

    public Presenter(Tablero tablero, Puntaje puntaje, VistaPrincipal vista) {
        this.tablero = tablero;
        this.puntaje = puntaje;
        this.vista = vista;
        
        configurarEventos();
        iniciarJuego();
    }

    private void configurarEventos() {
        // Asignar escuchadores a los botones en PanelBotones
        vista.getPanelBotones().getBtnArriba().addActionListener(e -> procesarMovimiento(38));
        vista.getPanelBotones().getBtnAbajo().addActionListener(e -> procesarMovimiento(40));
        vista.getPanelBotones().getBtnIzquierda().addActionListener(e -> procesarMovimiento(37));
        vista.getPanelBotones().getBtnDerecha().addActionListener(e -> procesarMovimiento(39));
        
        // Escuchador para reiniciar el juego
        vista.getPanelBotones().getBtnReiniciar().addActionListener(e -> reiniciarJuego());

        // Escuchador de teclado en la ventana principal
        vista.getFrame().addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                procesarMovimiento(e.getKeyCode());
            }
        });

        // Asegurar que la ventana pueda recibir eventos de teclado
        vista.getFrame().setFocusable(true);
        vista.getFrame().requestFocusInWindow();
    }

    public void iniciarJuego() {
        actualizarTodaLaVista();
    }

public void reiniciarJuego() {
    tablero.reiniciarTablero(); // Limpia el modelo y genera fichas nuevas
    actualizarTodaLaVista();    // Refresca puntaje, casillas y proxima ficha en la vista
    vista.getFrame().requestFocusInWindow();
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

        // Mantiene el foco en la ventana tras presionar un botón con el mouse
        vista.getFrame().requestFocusInWindow();
    }

    public void actualizarTodaLaVista() {
        for (int f = 0; f < 4; f++) {
            for (int c = 0; c < 4; c++) {
                vista.actualizarCasilla(f, c, tablero.mostrarValor(f,c));
            }
        }

        puntaje.calcularPuntaje(tablero);
        vista.actualizarPuntaje(puntaje.getPuntos());

        vista.actualizarSiguienteFicha(tablero.generarSiguienteFicha());
    }
}