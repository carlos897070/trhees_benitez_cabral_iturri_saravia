package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PrincipalWindow {

    private JFrame frame;
    private JLabel lblPuntaje;
    private JLabel lblSiguienteFicha; 
    private JLabel lblEstado;
    private JButton btnReiniciar;
    private JPanel panelTablero;
    private JLabel[][] casillas; // Este JLabel para la grilla 4x4

    private final int FILAS = 4;
    private final int COLUMNAS = 4;

    public PrincipalWindow() {
        initialize();
    }

    private void initialize() {
        setFrame(new JFrame("Threes! - Programación III"));
        // Dimensiones respetando el maximo de 1366x768
        getFrame().setBounds(100, 100, 500, 650);
        getFrame().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getFrame().setLocationRelativeTo(null);
        getFrame().setResizable(false);
        getFrame().getContentPane().setLayout(new BorderLayout(10, 10));

        // PANEL SUPERIOR (Puntaje y Siguiente Ficha) 
        JPanel panelSuperior = new JPanel(new GridLayout(1, 3, 10, 10));
        
        lblPuntaje = new JLabel("Puntaje: 0", SwingConstants.CENTER);
        lblPuntaje.setFont(new Font("Arial", Font.BOLD, 16));

        lblSiguienteFicha = new JLabel("Próxima: -", SwingConstants.CENTER);
        lblSiguienteFicha.setFont(new Font("Arial", Font.BOLD, 16));

        btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.setFocusable(false); // Importante para que el foco no interfiera con las flechas del teclado

        panelSuperior.add(lblPuntaje);
        panelSuperior.add(lblSiguienteFicha);
        panelSuperior.add(btnReiniciar);
        getFrame().getContentPane().add(panelSuperior, BorderLayout.NORTH);

        // PANEL CENTRAL (Grilla 4x4)
        panelTablero = new JPanel(new GridLayout(FILAS, COLUMNAS, 8, 8));
        panelTablero.setBackground(new Color(180, 200, 210));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        casillas = new JLabel[FILAS][COLUMNAS];

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                JLabel lbl = new JLabel("", SwingConstants.CENTER);
                lbl.setFont(new Font("Arial", Font.BOLD, 24));
                lbl.setOpaque(true);
                lbl.setBackground(Color.WHITE);
                lbl.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                casillas[i][j] = lbl;
                panelTablero.add(lbl);
            }
        }
        getFrame().getContentPane().add(panelTablero, BorderLayout.CENTER);

        // PANEL INFERIOR (Estado) 
        lblEstado = new JLabel(" Usa las flechas del teclado para mover las fichas", SwingConstants.CENTER);
        getFrame().getContentPane().add(lblEstado, BorderLayout.SOUTH);

        // Hace que la ventana reciba los toques de teclado altoque
        getFrame().setFocusable(true);
        getFrame().requestFocusInWindow();
    }

    // METODOS DE CONEXION PARA EL PRESENTER 

    public void setVisible(boolean visible) {
        getFrame().setVisible(visible);
    }

    // Hace que el Presenter se fije las flechas del teclado
    public void setTecladoListener(KeyListener listener) {
        getFrame().addKeyListener(listener);
    }

    // Hace que el Presenter se fije el boton de reinicio
    public void setReiniciarListener(ActionListener listener) {
        btnReiniciar.addActionListener(listener);
    }

    // Actualiza visualmente el numero de una casilla
    public void actualizarCasilla(int fila, int columna, int valor) {
        if (valor == 0) {
            casillas[fila][columna].setText("");
            casillas[fila][columna].setBackground(Color.WHITE);
        } 
		
		else {
            casillas[fila][columna].setText(String.valueOf(valor));

            if (valor == 1) casillas[fila][columna].setBackground(new Color(102, 204, 255));
            else if (valor == 2) casillas[fila][columna].setBackground(new Color(255, 102, 128));
            else casillas[fila][columna].setBackground(Color.WHITE);
        }
    }

    public void actualizarPuntaje(int puntaje) {
        lblPuntaje.setText("Puntaje: " + puntaje);
    }

    public void actualizarSiguienteFicha(int valor) {
        lblSiguienteFicha.setText("Proxima: " + valor);
    }

    public void mostrarMensajeEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }

	public JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
	}
    
    
}