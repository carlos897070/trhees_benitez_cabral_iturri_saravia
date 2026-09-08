package view;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class PanelInformacion {

	private JPanel panel;
    private Color colorPanelFondo, colorCasillas, colorBordes;

    public PanelInformacion() {

    	this.panel = new JPanel();
    	this.panel.setLayout(null);
        this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorCasillas = new Color(128, 128, 128);
        this.colorBordes = new Color(12, 12, 12);
        
        crearPanelInformacion();
    }
    
    public void crearPanelInformacion()
    {
    	
    	panel.setBackground(colorPanelFondo);
    	
    	// Paneles superiores
        JPanel puntajeActual = new JPanel();
        puntajeActual.setBounds(0, 0, 60, 44);
        puntajeActual.setBackground(colorCasillas);
        puntajeActual.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        panel.add(puntajeActual);
        
        JPanel mejorPuntaje = new JPanel();
        mejorPuntaje.setBounds(80, 0, 80, 44);
        mejorPuntaje.setBackground(colorCasillas);
        mejorPuntaje.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        panel.add(mejorPuntaje);
        
        JPanel proximaFicha = new JPanel();
        proximaFicha.setBounds(180, 0, 60, 44);
        proximaFicha.setBackground(colorCasillas);
        proximaFicha.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
        panel.add(proximaFicha);
    }
    
    public JPanel getPanelInformacion()
    {
    	return panel;
    }
}
