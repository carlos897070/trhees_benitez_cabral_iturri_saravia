package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelTablero {

    private JPanel panel;
    private JPanel[][] casillas;
    private JLabel[][] etiquetas; // Guardamos las etiquetas para actualizar su texto
    private Color colorPanelFondo, colorCasillas, colorBordes;

    public PanelTablero() {
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.casillas = new JPanel[4][4];
        this.etiquetas = new JLabel[4][4];
        this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorCasillas = new Color(128, 128, 128);
        this.colorBordes = new Color(12, 12, 12);
        
        crearTablero();
    }

    private void crearTablero() {
        panel.setBackground(colorPanelFondo);

        for (int fil = 0; fil < 4; fil++) {
            for (int col = 0; col < 4; col++) {

                int x = col * 90;
                int y = fil * 90;

                JPanel nuevo = new JPanel();
                nuevo.setBackground(colorCasillas);
                nuevo.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
                nuevo.setBounds(x, y, 80, 80);

                // Crear la etiqueta dentro del panel de la casilla
                JLabel ficha = new JLabel("", SwingConstants.CENTER);
                ficha.setFont(new Font("Arial", Font.BOLD, 36));
                ficha.setForeground(Color.WHITE);
                
                nuevo.add(ficha);
                casillas[fil][col] = nuevo;
                etiquetas[fil][col] = ficha; // Guardamos la referencia

                panel.add(nuevo);
            }
        }
    }

    // Método que llamará VistaPrincipal / Presenter para actualizar cada casilla
    public void actualizarCasilla(int fil, int col, int valor) {
        if (valor == 0) {
            etiquetas[fil][col].setText(""); // Vacía si es 0
        } else {
            etiquetas[fil][col].setText(String.valueOf(valor));
        }
    }

    public JPanel getPanel() {
        return panel;
    }
}