package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class VistaPrincipal {

    private static final int ANCHO = 1000;
    private static final int ALTO = 700;
    
    private JFrame frame;
    private static Color colorFondoInicial = new Color(5, 43, 25);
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
        frame = new JFrame("Threes");
        frame.setBounds(100, 100, ANCHO, ALTO);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.getContentPane().setBackground(colorFondoInicial);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(null);
        
       // Creamos un panel contenedor que dibuja la imagen de neón nativamente de fondo
        javax.swing.JPanel panelFondo = new javax.swing.JPanel() {
            private java.awt.Image imagen = new javax.swing.ImageIcon(getClass().getResource("/view/fondo_neon.jpg")).getImage();
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panelFondo.setLayout(null);
        frame.setContentPane(panelFondo); // Reemplazamos el contentPane por este panel con fondo

        // Se añade el tablero
        frame.getContentPane().add(panelTablero.getPanelTablero());
        panelTablero.getPanelTablero().setBounds(325, 120, 350, 350);
        
        // Se añade el panel superior de información
        frame.getContentPane().add(panelSuperior.getPanelInformacion());
        panelSuperior.getPanelInformacion().setBounds(380, 50, 240, 44);
        
        // Se añade el panel de botones
        frame.getContentPane().add(panelBotones.getPanelBotones());
        panelBotones.getPanelBotones().setBounds(355, 493, 290, 161);
        
        // Títulos de paneles superiores
        JLabel labelPuntaje = new JLabel("Score");
        labelPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelPuntaje.setForeground(Color.WHITE);
        labelPuntaje.setBounds(380, 28, 60, 14);
        frame.getContentPane().add(labelPuntaje);
        
        JLabel labelMejorPuntaje = new JLabel("Best");
        labelMejorPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelMejorPuntaje.setForeground(Color.WHITE);
        labelMejorPuntaje.setBounds(460, 28, 46, 14);
        frame.getContentPane().add(labelMejorPuntaje);
        
        JLabel labelSiguienteFicha = new JLabel("Next");
        labelSiguienteFicha.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelSiguienteFicha.setForeground(Color.WHITE);
        labelSiguienteFicha.setBounds(560, 28, 46, 14);
        frame.getContentPane().add(labelSiguienteFicha);
        
        // Boton individual para seleccionar el tema
        botonTema.setForeground(new Color(0, 0, 0));
        botonTema.setFont(new Font("Arial", Font.BOLD, 12));
        botonTema.setBounds(0, 0, 90, 30);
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

    public static Color getColorFondo() {
        return colorFondoInicial;
    }
    
    public void cambiarTema() {
    	
    	Color colorBotones = panelBotones.getColorBotones();
    	Color colorFondo = colorFondoInicial;
    	temaActual = temaActual.cambiarEstado();
    	
    	if(temaActual == Tema.INTERFAZ1)
    	{
    		colorFondo = colorFondoInicial;
    		colorBotones = panelBotones.getColorBotones();
    	}
    	
    	if(temaActual == Tema.INTERFAZ2)
    	{
    		colorFondo = new Color(10, 15, 30);
    		colorBotones = new Color(180, 0, 255);
    	}
    	
    	if(temaActual == Tema.INTERFAZ3)
    	{
    		colorFondo = new Color(20,75, 80);
    		colorBotones = new Color(245, 230, 175);
    	}
    	if(temaActual == Tema.INTERFAZ4)
    	{
    		colorFondo = new Color(105, 55, 30);
    		colorBotones = new Color(190, 125, 65);
    	}
    	
    	frame.getContentPane().setBackground(colorFondo);
        panelBotones.getPanelBotones().setBackground(colorFondo);
        panelTablero.getPanelTablero().setBackground(colorFondo);
        panelSuperior.getPanelInformacion().setBackground(colorFondo);
        panelBotones.cambiarColorBotones(colorBotones);
        botonTema.setBackground(colorBotones);
        
    	
    }
    
    public JButton getBotonTema()
    {
    	return botonTema;
    }
}