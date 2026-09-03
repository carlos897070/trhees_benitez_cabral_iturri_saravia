package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;

import bridge.Present;
import bridge.Observador;
import model.Tablero;

public class PrincipalWindow implements InterfazVista {

    private JFrame frame;
    private Present presentador; 
    private Tablero tablero;
    
    // Matriz de etiquetas para representar visualmente el tablero 4x4
    private JLabel[][] matrizCeldas = new JLabel[4][4];

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch(Exception e) {}
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    PrincipalWindow window = new PrincipalWindow();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public PrincipalWindow() {
        this.tablero = new Tablero();
        this.presentador = new Present(this.tablero, new Observador(this));
        
        initialize();
        actualizarInterfaz(); // Pintamos el tablero inicial al abrir la ventana
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Threes");
        frame.setBounds(100, 100, 450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(null);

        // Color de fondo general (Threes)
        Color colorFondoThrees = new Color(74, 45, 61); 
        frame.getContentPane().setBackground(colorFondoThrees);

        // Panel contenedor para la grilla 4x4 del tablero
        JPanel panelTablero = new JPanel();
        panelTablero.setBounds(35, 50, 365, 365);
        panelTablero.setLayout(new GridLayout(4, 4, 8, 8)); // 4 filas, 4 columnas con 8px de separación
        panelTablero.setBackground(new Color(50, 30, 42)); // Fondo interno del tablero

        // Creamos las 16 celdas de la grilla
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JLabel celda = new JLabel("", JLabel.CENTER);
                celda.setOpaque(true);
                celda.setFont(new Font("Arial", Font.BOLD, 32));
                celda.setForeground(new Color(80, 80, 80));
                matrizCeldas[i][j] = celda;
                panelTablero.add(celda);
            }
        }

        frame.getContentPane().add(panelTablero);
    }

    @Override
    public void actualizarInterfaz() {
        // Recorremos el modelo (tablero) y actualizamos los textos y colores en la vista
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int valor = tablero.mostrarValor(i, j);
                
                if (valor == 0) {
                    matrizCeldas[i][j].setText("");
                    matrizCeldas[i][j].setBackground(new Color(215, 205, 210)); // Celda vacía
                } else {
                    matrizCeldas[i][j].setText(String.valueOf(valor));
                    
                    // Colores clásicos básicos de Threes según la ficha
                    if (valor == 1) {
                        matrizCeldas[i][j].setBackground(new Color(112, 209, 242)); // Azul para el 1
                    } else if (valor == 2) {
                        matrizCeldas[i][j].setBackground(new Color(242, 112, 149)); // Rojo/Rosado para el 2
                    } else {
                        matrizCeldas[i][j].setBackground(new Color(255, 255, 255)); // Blanco para los múltiplos de 3
                    }
                }
            }
        }
    }

    @Override
    public void notificarGameOver(int puntajeFinal) {
        System.out.println("¡Game Over! Puntaje final: " + puntajeFinal);
    }
}