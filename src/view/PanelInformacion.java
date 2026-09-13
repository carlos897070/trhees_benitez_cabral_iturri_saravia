package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelInformacion {

    private JPanel panelPrincipal;
    private Color colorPanelFondo, colorCasillaVacia, colorBordes,
    colorCasilla1, colorCasilla2, colorCasillaMultiplo3, colorPuntajeActual, ColorMejorPuntaje;
    private static Font fuente = new Font("Arial", Font.BOLD, 18);

    // Etiquetas para mostrar la información
    private JLabel lblPuntajeActual;
    private JLabel lblMejorPuntaje;
    private JLabel lblProximaFicha;
    
    private JPanel panelProximaFicha;
    private JPanel panelPuntajeActual;
    private JPanel panelMejorPuntaje;

    public PanelInformacion() {
        this.panelPrincipal = new JPanel();
        this.panelPrincipal.setLayout(null);
        
        this.panelProximaFicha = new JPanel();
        this.panelPuntajeActual = new JPanel();
        this.panelMejorPuntaje = new JPanel();
        
        this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorCasillaVacia = new Color(68, 68, 68);
        this.colorBordes = new Color(12, 12, 12);
        this.colorCasilla1 = PanelTablero.colorCasilla1;
        this.colorCasilla2 = PanelTablero.colorCasilla2;
        this.colorCasillaMultiplo3 = PanelTablero.colorCasillaMultiplo3;
        this.colorPuntajeActual = new Color(222, 2, 192);
        this.ColorMejorPuntaje = new Color(19, 198, 12);
        
        
        crearPanelInformacion();
    }
    
    private void crearPanelInformacion() {
    	
        this.panelPrincipal.setBackground(colorPanelFondo);

        // 1. Puntaje actual
        this.panelPuntajeActual.setBounds(0, 0, 60, 44);
        this.panelPuntajeActual.setBackground(colorCasillaVacia);
        this.panelPuntajeActual.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        this.lblPuntajeActual = new JLabel("0", SwingConstants.CENTER);
        this.lblPuntajeActual.setFont(fuente);
        this.lblPuntajeActual.setForeground(colorPuntajeActual);
        this.panelPuntajeActual.add(lblPuntajeActual);
        this.panelPrincipal.add(panelPuntajeActual);
        
        // 2. Mejor puntaje
        this.panelMejorPuntaje.setBounds(80, 0, 80, 44);
        this.panelMejorPuntaje.setBackground(colorCasillaVacia);
        this.panelMejorPuntaje.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        this.lblMejorPuntaje = new JLabel("0", SwingConstants.CENTER);
        this.lblMejorPuntaje.setFont(fuente);
        this.lblMejorPuntaje.setForeground(ColorMejorPuntaje);
        this.panelMejorPuntaje.add(lblMejorPuntaje);
        this.panelPrincipal.add(panelMejorPuntaje);
        
        // 3. Próxima ficha
        this.panelProximaFicha.setBounds(180, 0, 60, 44);
        this.panelProximaFicha.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        this.lblProximaFicha = new JLabel("", SwingConstants.CENTER);
        this.panelProximaFicha.add(lblProximaFicha);
        this.panelPrincipal.add(panelProximaFicha);
        
    }
    
    private void actualizarColorCasillaSiguienteFicha(
    		Color colorCasillaVacia, Color colorCasilla1, Color colorCasilla2, Color colorCasillaMultiplo3)
    {
    	if(lblProximaFicha.getText().isEmpty())
    	{
    		panelProximaFicha.setBackground(colorCasillaVacia);
    		lblProximaFicha.setForeground(Color.WHITE);
    		lblProximaFicha.setFont(fuente);
    		return;
    	}
    	
    	if(lblProximaFicha.getText().equals("1")) 
    		panelProximaFicha.setBackground(colorCasilla1);
    		lblProximaFicha.setForeground(Color.WHITE);
    		lblProximaFicha.setFont(fuente);
    	
    	if(lblProximaFicha.getText().equals("2"))
    	{
    		panelProximaFicha.setBackground(colorCasilla2);
    		lblProximaFicha.setForeground(Color.WHITE);
    		lblProximaFicha.setFont(fuente);
    	}
    	if(Integer.parseInt(lblProximaFicha.getText())%3 == 0)
    	{
    		panelProximaFicha.setBackground(colorCasillaMultiplo3);
    		lblProximaFicha.setForeground(Color.BLACK);
    		lblProximaFicha.setFont(fuente);
    	}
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
        actualizarColorCasillaSiguienteFicha(colorCasillaVacia, colorCasilla1, colorCasilla2, colorCasillaMultiplo3);
    }
    
    public JPanel getPanelInformacion() {
        return panelPrincipal;
    }
}