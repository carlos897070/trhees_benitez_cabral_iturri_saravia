package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelInformacion {

    private JPanel panelContenedor;
    private Color colorCasillaVacia, colorBordes,
    colorCasilla1, colorCasilla2, colorCasillaMultiplo3, colorPuntajeActual, ColorMejorPuntaje;
    private static Font fuente = new Font("Arial", Font.BOLD, 18);

    // Etiquetas para mostrar la información
    private JLabel lblPuntajeActual;
    private JLabel lblMejorPuntaje;
    private JLabel lblProximaFicha;
    private JLabel lblTiempo;
    
    //private JLabel lblTiempo;
    private JPanel panelProximaFicha;
    private JPanel panelPuntajeActual;
    private JPanel panelMejorPuntaje;
    private JPanel panelTiempo;

    public PanelInformacion() {
    	
        this.panelContenedor = new JPanel();
        this.panelContenedor.setLayout(null);
        this.panelContenedor.setOpaque(false);
        
        this.panelProximaFicha = new JPanel();
        this.panelPuntajeActual = new JPanel();
        this.panelMejorPuntaje = new JPanel();
        this.panelTiempo = new JPanel();
        
        this.colorCasillaVacia = PanelTablero.colorCasillaVacia;
        this.colorBordes = new Color(12, 12, 12);
        this.colorCasilla1 = PanelTablero.colorCasilla1;
        this.colorCasilla2 = PanelTablero.colorCasilla2;
        this.colorCasillaMultiplo3 = PanelTablero.colorCasillaMultiplo3;
        this.colorPuntajeActual = new Color(240, 30, 100);
        this.ColorMejorPuntaje = new Color(0, 220, 230);
        
        crearTitulosPaneles();
        crearPanelInformacion();
    }
    
    private void crearTitulosPaneles()
    {
    	// Títulos de paneles superiores
    	
    	JLabel labelTiempo = new JLabel("Time");
        labelTiempo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelTiempo.setForeground(Color.WHITE);
        labelTiempo.setBounds(0, 0, 60, 15);
        panelContenedor.add(labelTiempo);
    	
        JLabel labelPuntaje = new JLabel("Score");
        labelPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelPuntaje.setForeground(Color.WHITE);
        labelPuntaje.setBounds(90, 0, 60, 15);
        panelContenedor.add(labelPuntaje);
        
        JLabel labelMejorPuntaje = new JLabel("Best");
        labelMejorPuntaje.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelMejorPuntaje.setForeground(Color.WHITE);
        labelMejorPuntaje.setBounds(180, 0, 46, 15);
        panelContenedor.add(labelMejorPuntaje);
        
        JLabel labelSiguienteFicha = new JLabel("Next");
        labelSiguienteFicha.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
        labelSiguienteFicha.setForeground(Color.WHITE);
        labelSiguienteFicha.setBounds(270, 0, 46, 15);
        panelContenedor.add(labelSiguienteFicha);
    }
    
    private void crearPanelInformacion() {

    	// 1. Tiempo
    	this.panelTiempo.setBounds(0, 20, 80, 45);
    	this.panelTiempo.setBackground(colorCasilla1);
    	this.panelTiempo.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
    	this.panelContenedor.add(panelTiempo);
    	
    	this.lblTiempo = new JLabel("0", SwingConstants.CENTER);
        this.lblTiempo.setFont(fuente);
        this.lblTiempo.setForeground(Color.WHITE);
        this.panelTiempo.add(lblTiempo);
        
        // 2. Puntaje actual
        this.panelPuntajeActual.setBounds(90, 20, 80, 45);
        this.panelPuntajeActual.setBackground(colorCasillaVacia);
        this.panelPuntajeActual.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        this.lblPuntajeActual = new JLabel("0", SwingConstants.CENTER);
        this.lblPuntajeActual.setFont(fuente);
        this.lblPuntajeActual.setForeground(colorPuntajeActual);
        this.panelPuntajeActual.add(lblPuntajeActual);
        this.panelContenedor.add(panelPuntajeActual);
        
        // 3. Mejor puntaje
        this.panelMejorPuntaje.setBounds(180, 20, 80, 44);
        this.panelMejorPuntaje.setBackground(colorCasillaVacia);
        this.panelMejorPuntaje.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        
        this.lblMejorPuntaje = new JLabel("0", SwingConstants.CENTER);
        this.lblMejorPuntaje.setFont(fuente);
        this.lblMejorPuntaje.setForeground(ColorMejorPuntaje);
        this.panelMejorPuntaje.add(lblMejorPuntaje);
        this.panelContenedor.add(panelMejorPuntaje);
        
        // 4. Próxima ficha
        this.panelProximaFicha.setBounds(270, 20, 80, 44);
        this.panelProximaFicha.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        this.lblProximaFicha = new JLabel("", SwingConstants.CENTER);
        this.panelProximaFicha.add(lblProximaFicha);
        this.panelContenedor.add(panelProximaFicha);   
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
    
    public void cambiarColorCasillasSuperiores(Color colorCasillaVacia, Color colorCasilla1, 
            Color colorCasilla2, Color colorCasillaMultiplo3)
    {
        // Actualizamos los colores guardados en PanelInformacion
        this.colorCasillaVacia = colorCasillaVacia;
        this.colorCasilla1 = colorCasilla1;
        this.colorCasilla2 = colorCasilla2;
        this.colorCasillaMultiplo3 = colorCasillaMultiplo3;

        // Aplicamos los nuevos colores
        actualizarColorCasillaSiguienteFicha(
            colorCasillaVacia,
            colorCasilla1,
            colorCasilla2,
            colorCasillaMultiplo3
        );

        this.panelPuntajeActual.setBackground(colorCasillaVacia);
        this.panelMejorPuntaje.setBackground(colorCasillaVacia);
        this.panelTiempo.setBackground(colorCasilla1);
    }
    
    public void cambiarColorPuntajes(Color color1, Color color2)
    {
    	this.lblPuntajeActual.setForeground(color1);
    	this.lblMejorPuntaje.setForeground(color2);
    }

    // Métodos para actualizar los valores desde afuera
    public void actualizarTiempo(int segundos) {
        lblTiempo.setText(String.valueOf(segundos));
    }
    
    public void actualizarPuntaje(int puntaje) {
        lblPuntajeActual.setText(String.valueOf(puntaje));
    }

    public void actualizarMejorPuntaje(int mejorPuntaje) {
        lblMejorPuntaje.setText(String.valueOf(mejorPuntaje));
    }

    public void actualizarSiguienteFicha(int valorFicha) {
        lblProximaFicha.setText(String.valueOf(valorFicha));
        actualizarColorCasillaSiguienteFicha(this.colorCasillaVacia, this.colorCasilla1, 
        		this.colorCasilla2, this.colorCasillaMultiplo3);
    }
    
    public JPanel getPanelInformacion() {
        return panelContenedor;
    }
}