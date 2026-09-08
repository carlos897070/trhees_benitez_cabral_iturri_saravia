package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelInformacion {

    private JPanel panel;
    private Color colorPanelFondo, colorCasillas, colorBordes;

    // Etiquetas para mostrar la información
    private JLabel lblPuntajeActual;
    private JLabel lblMejorPuntaje;
    private JLabel lblProximaFicha;

    public PanelInformacion() {
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorCasillas = new Color(128, 128, 128);
        this.colorBordes = new Color(12, 12, 12);
        
        crearPanelInformacion();
    }
    
    public void crearPanelInformacion() {
        panel.setBackground(colorPanelFondo);
        
        // Font común para las etiquetas
        Font fuente = new Font("Arial", Font.BOLD, 18);

        // 1. Puntaje actual
        JPanel puntajeActual = new JPanel();
        puntajeActual.setBounds(0, 0, 60, 44);
        puntajeActual.setBackground(colorCasillas);
        puntajeActual.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        lblPuntajeActual = new JLabel("0", SwingConstants.CENTER);
        lblPuntajeActual.setFont(fuente);
        lblPuntajeActual.setForeground(Color.WHITE);
        puntajeActual.add(lblPuntajeActual);
        panel.add(puntajeActual);
        
        // 2. Mejor puntaje
        JPanel mejorPuntaje = new JPanel();
        mejorPuntaje.setBounds(80, 0, 80, 44);
        mejorPuntaje.setBackground(colorCasillas);
        mejorPuntaje.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        lblMejorPuntaje = new JLabel("0", SwingConstants.CENTER);
        lblMejorPuntaje.setFont(fuente);
        lblMejorPuntaje.setForeground(Color.WHITE);
        mejorPuntaje.add(lblMejorPuntaje);
        panel.add(mejorPuntaje);
        
        // 3. Próxima ficha
        JPanel proximaFicha = new JPanel();
        proximaFicha.setBounds(180, 0, 60, 44);
        proximaFicha.setBackground(colorCasillas);
        proximaFicha.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        lblProximaFicha = new JLabel("-", SwingConstants.CENTER);
        lblProximaFicha.setFont(fuente);
        lblProximaFicha.setForeground(Color.WHITE);
        proximaFicha.add(lblProximaFicha);
        panel.add(proximaFicha);
    }

    // Métodos para actualizar los valores desde afuera
    public void actualizarPuntaje(int puntaje) {
        lblPuntajeActual.setText(String.valueOf(puntaje));
    }

    public void actualizarMejorPuntaje(int mejorPuntaje) {
        lblMejorPuntaje.setText(String.valueOf(mejorPuntaje));
    }

    public void actualizarSiguienteFicha(int valorFicha) {
        lblProximaFicha.setText(String.valueOf(valorFicha));
    }
    
    public JPanel getPanelInformacion() {
        return panel;
    }
}