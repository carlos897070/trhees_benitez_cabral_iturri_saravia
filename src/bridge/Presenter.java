package bridge;

import java.awt.Color;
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
    
    private static final int FILAS = 4;
    private static final int COLUMNAS = 4;

    public Presenter(Tablero tablero, Puntaje puntaje, VistaPrincipal vista) {
    	
        this.tablero = tablero;
        this.puntaje = puntaje;
        this.vista = vista;
        iniciarJuego();
    }

    private void configurarEventos() {
    	
        // Agrega los eventos a los 5 botones del juego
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
        
        vista.getPanelBotones().getBtnReiniciar().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		reiniciarJuego();
        	}
        });
        
        vista.getBotonTema().addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		vista.cambiarTema();
        	}
        });
    }

    public void iniciarJuego() {
        actualizarTodaLaVista();
        configurarEventos();
    }

    public void reiniciarJuego() {
    	
    	tablero.reiniciarTablero(); // Limpia el modelo y genera fichas nuevas
    	actualizarTodaLaVista();    // Refresca puntaje, casillas y proxima ficha en la vista
    }

    public void procesarMovimiento(JButton boton) {
    	
        if (tablero.esGameOver()) {
            vista.mostrarMensajeEstado("¡Game Over!");
            reiniciarJuego();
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
                reiniciarJuego();
                return;
            }
        }
    }

    public void actualizarTodaLaVista() {
    	
        for (int fil = 0; fil < FILAS; fil++) {
            for (int col = 0; col < COLUMNAS; col++) {
                vista.actualizarCasilla(fil, col, tablero.mostrarValor(fil ,col));
            }
        }

        puntaje.calcularPuntaje(tablero);
        vista.actualizarPuntaje(puntaje.getPuntos());
        vista.actualizarMejorPuntaje(puntaje.cargarMejorPuntaje());
        vista.actualizarSiguienteFicha(tablero.generarSiguienteFicha());
    }
}