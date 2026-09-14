package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class VistaPrincipal {

    private static final int ANCHO = 1000;
    private static final int ALTO = 700;
    
    private JFrame frame;
    private Color colorFondoInicial = new Color(12, 18, 32);
    private PanelInformacion panelSuperior;
    private PanelTablero panelTablero;
    private PanelBotones panelBotones;
    private JButton botonTema;
    private Tema temaActual = Tema.INTERFAZ1;

    public VistaPrincipal() {
        this.panelTablero = new PanelTablero();
        this.panelSuperior = new PanelInformacion();
        this.panelBotones = new PanelBotones();
        this.botonTema = new JButton("Theme");
        
        initialize();
    }

    private void initialize() {
        // Ventana principal
        frame = new JFrame("Threes!!!");
        frame.setBounds(100, 100, ANCHO, ALTO);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(colorFondoInicial);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(null);
        
        // Se añade el tablero
        frame.getContentPane().add(panelTablero.getPanelTablero());
        panelTablero.getPanelTablero().setBounds(325, 120, 350, 350);
        
        // Se añade el panel superior de información
        frame.getContentPane().add(panelSuperior.getPanelInformacion());
        panelSuperior.getPanelInformacion().setBounds(325, 20, 350, 70);
        
        // Se añade el panel de botones
        frame.getContentPane().add(panelBotones.getPanelBotones());
        panelBotones.getPanelBotones().setBounds(355, 493, 290, 161);
        
        // Boton individual para seleccionar el tema
        botonTema.setForeground(new Color(0, 0, 0));
        botonTema.setFont(new Font("Segoe Print", Font.BOLD, 14));
        botonTema.setBounds(9, 623, 90, 30);
        botonTema.setBackground(panelBotones.getColorBotones());
        frame.getContentPane().add(botonTema);
        
    }

    // --- Métodos delegados para que el Presenter comunique cambios a la Vista ---

    public void actualizarCasilla(int fil, int col, int valor) {
        panelTablero.actualizarCasilla(fil, col, valor);
    }

    public void actualizarPuntaje(int puntos) {
        panelSuperior.actualizarPuntaje(puntos);
    }
    
    public void actualizarMejorPuntaje(int puntos) {
        panelSuperior.actualizarMejorPuntaje(puntos);
    }

    public void actualizarSiguienteFicha(int ficha) {
        panelSuperior.actualizarSiguienteFicha(ficha);
    }

    public void mostrarMensajeEstado(String mensaje) {
        JOptionPane.showMessageDialog(frame, mensaje);
    }
    
    public void actualizarTiempo(int segundos) {
		panelSuperior.actualizarTiempo(segundos);
	}

    // --- getters de la Vista y Paneles ---

    public JFrame getFrame() {
        return frame;
    }

    public PanelBotones getPanelBotones() {
        return panelBotones;
    }

    public PanelInformacion getPanelSuperior() {
        return panelSuperior;
    }

    public PanelTablero getPanelTablero() {
        return panelTablero;
    }

    public Color getColorFondo() {
        return colorFondoInicial;
    }
    
    public void cambiarTema()
    {
    	establecerColoresTema();
    	aplicarColoresTema();
    }
    
    private void aplicarColoresTema() {
    	
    	// Actualizo todos los colores de la interfaz
    	
    	// Fondo
    	frame.getContentPane().setBackground(colorFondoInicial);
        
        // Color botones
        panelBotones.cambiarColorBotones(panelBotones.getColorBotones());
        botonTema.setBackground(panelBotones.getColorBotones());
        
        // Casillas del tablero
        panelTablero.cambiarColorCasillas(panelTablero.getCasillas(), panelTablero.getEtiquetas(), 
        		PanelTablero.colorCasillaVacia, PanelTablero.colorCasilla1, 
        		PanelTablero.colorCasilla2, PanelTablero.colorCasillaMultiplo3);
        
        // Casillas del panel superior y fuente de panel superior
        panelSuperior.cambiarColorCasillasSuperiores(PanelTablero.colorCasillaVacia, PanelTablero.colorCasilla1, 
        		PanelTablero.colorCasilla2, PanelTablero.colorCasillaMultiplo3);
        panelSuperior.cambiarColorPuntajes(PanelTablero.colorCasilla2, PanelTablero.colorCasillaMultiplo3);
    	
    }
    
    private void establecerColoresTema()
    {
    	
    	temaActual = temaActual.cambiarEstadoTema();
    	
    	if(temaActual == Tema.INTERFAZ1)
    	{
    		colorFondoInicial = new Color(12, 18, 32);
    		panelBotones.setColorBotones(new Color(180, 40, 230));
    		PanelTablero.colorCasillaVacia = new Color(30, 45, 65);
    		PanelTablero.colorCasilla1 = new Color(80, 50, 220);
    		PanelTablero.colorCasilla2 = new Color(240, 30, 100);
    		PanelTablero.colorCasillaMultiplo3 = new Color(0, 220, 230);
        	
    	}else if(temaActual == Tema.INTERFAZ2)
    	{
    		colorFondoInicial = new Color(30, 75, 55);
    		panelBotones.setColorBotones(new Color(210, 170, 70));
    		PanelTablero.colorCasillaVacia = new Color(50, 90, 70);
    		PanelTablero.colorCasilla1 = new Color(50, 150, 100);
    		PanelTablero.colorCasilla2 = new Color(200, 70, 55);
    		PanelTablero.colorCasillaMultiplo3 = new Color(240, 220, 150);
    		
    	}else if(temaActual == Tema.INTERFAZ3)
    	{
    		colorFondoInicial = new Color(25, 25, 25);
    		panelBotones.setColorBotones(new Color(220, 45, 55));
    		PanelTablero.colorCasillaVacia = new Color(55, 55, 55);
    		PanelTablero.colorCasilla1 = new Color(40, 110, 220);
    		PanelTablero.colorCasilla2 = new Color(220, 41, 51);
    		PanelTablero.colorCasillaMultiplo3 = new Color(245, 191, 50);
    	}
    	else if(temaActual == Tema.INTERFAZ4)
    	{
    		colorFondoInicial = new Color(105, 55, 30);
    		panelBotones.setColorBotones(new Color(190, 125, 65));
    		PanelTablero.colorCasillaVacia = new Color(80, 45, 25);
    		PanelTablero.colorCasilla1 = new Color(240, 175, 30);
    		PanelTablero.colorCasilla2 = new Color(210, 65, 40);
    		PanelTablero.colorCasillaMultiplo3 = new Color(245, 220, 170);
    	}
    }
    
    public JButton getBotonTema()
    {
    	return botonTema;
    }

	public void activarJugadaSugerida(int[] jugadaSugerida) {
		
		panelTablero.prenderCasillasJugadaSugerida(jugadaSugerida[0], jugadaSugerida[1],
    			jugadaSugerida[2], jugadaSugerida[3]);
	}

	
}