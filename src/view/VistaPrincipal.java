package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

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

    private void initialize() {
        // Ventana principal
        frame = new JFrame("Threes");
        frame.setBounds(100, 100, ANCHO, ALTO);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(colorFondo);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(null);
        
        // Se añade el tablero
        frame.getContentPane().add(panelTablero.getPanel());
        panelTablero.getPanel().setBounds(325, 120, 350, 350);
        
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
        return colorFondo;
    }
}