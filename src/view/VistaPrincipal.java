package view;

import java.awt.Color;
import javax.swing.JFrame;
import java.awt.Font;
import javax.swing.JLabel;

public class VistaPrincipal {

	private static final int ANCHO = 1000;
	private static final int ALTO = 700;
	
	private JFrame frame;
	private static Color colorFondo = new Color(45, 100, 125);
	private PanelInformacion panelSuperior;
	private PanelTablero panelTablero;
	private PanelBotones panelBotones;

	public VistaPrincipal() {
		
		this.panelTablero = new PanelTablero();
		this.panelSuperior = new PanelInformacion();
		this.panelBotones = new PanelBotones();
		initialize();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		// Ventana principal
		frame = new JFrame("Trhees");
		frame.setBounds(100, 100, ANCHO, ALTO);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setBackground(colorFondo);
		frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(null);
        
        // Se añade el tablero al frame y se definen sus dimensiones
        frame.getContentPane().add(panelTablero.getPanel());
        panelTablero.getPanel().setBounds(325, 120, 350, 350);
        
        // Se añade el panel superior de informacion
        frame.getContentPane().add(panelSuperior.getPanelInformacion());
        panelSuperior.getPanelInformacion().setBounds(380, 50, 240, 44);
        
        // Se añade el panel de botones
        frame.getContentPane().add(panelBotones.getPanelBotones());
        panelBotones.getPanelBotones().setBounds(355, 493, 290, 161);
        
        
        // Titulos de paneles superiores
        JLabel labelPuntaje = new JLabel("Score");
        labelPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelPuntaje.setForeground(new Color(255, 255, 255));
        labelPuntaje.setBounds(380, 28, 60, 14);
        frame.getContentPane().add(labelPuntaje);
        
        JLabel labelMejorPuntaje = new JLabel("Best");
        labelMejorPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelMejorPuntaje.setForeground(new Color(255, 255, 255));
        labelMejorPuntaje.setBounds(460, 28, 46, 14);
        frame.getContentPane().add(labelMejorPuntaje);
        
        JLabel labelSiguienteFicha = new JLabel("Next");
        labelSiguienteFicha.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelSiguienteFicha.setForeground(new Color(255, 255, 255));
        labelSiguienteFicha.setBounds(560, 28, 46, 14);
        frame.getContentPane().add(labelSiguienteFicha);
        
        panelTablero.iniciarTablero();
        
	}
	
	public JFrame getFrame()
	{
		return frame;
	}
	
	public static Color getColorFondo()
	{
		return colorFondo;
	}
}
