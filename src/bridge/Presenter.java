package bridge;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JButton;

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
        vista.getPanelBotones().getBtnArriba().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		procesarMovimiento(vista.getPanelBotones().getBtnArriba());
        	}
        });
        vista.getPanelBotones().getBtnAbajo().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		procesarMovimiento(vista.getPanelBotones().getBtnAbajo());
        	}
        });
        vista.getPanelBotones().getBtnIzquierda().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		procesarMovimiento(vista.getPanelBotones().getBtnIzquierda());
        	}
        });
        vista.getPanelBotones().getBtnDerecha().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		procesarMovimiento(vista.getPanelBotones().getBtnDerecha());
        	}
        });
        
        // Escuchador para reiniciar el juego
        vista.getPanelBotones().getBtnReiniciar().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		reiniciarJuego();
        	}
        });
    }

    public void iniciarJuego() {
        actualizarTodaLaVista();
    }

    public void reiniciarJuego() {
    	tablero.reiniciarTablero(); // Limpia el modelo y genera fichas nuevas
    	actualizarTodaLaVista();    // Refresca puntaje, casillas y proxima ficha en la vista
    	vista.getFrame().requestFocusInWindow();
}

    public void procesarMovimiento(JButton boton) {
    	
        if (tablero.esGameOver()) {
            vista.mostrarMensajeEstado("¡Game Over!");
            return;
        }

        boolean seMovio = false;
        
        if(boton.equals(vista.getPanelBotones().getBtnArriba()))
        	seMovio = tablero.moverArriba();
        if(boton.equals(vista.getPanelBotones().getBtnAbajo()))
        	seMovio = tablero.moverAbajo();
        if(boton.equals(vista.getPanelBotones().getBtnIzquierda()))
        	seMovio = tablero.moverIzquierda();
        if(boton.equals(vista.getPanelBotones().getBtnDerecha()))
        	seMovio = tablero.moverDerecha();

        if (seMovio) {
            actualizarTodaLaVista();

            if (tablero.esGameOver()) {
                vista.mostrarMensajeEstado("¡Game Over!");
            }
        }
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