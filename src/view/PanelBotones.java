package view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanelBotones {
	
	private JPanel panel;
    private Color colorPanelFondo, colorBotones;
    
    public PanelBotones()
    {
    	this.panel = new JPanel();
    	this.panel.setLayout(null);
    	this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorBotones = new Color(255, 22, 255);
        crearPanelBotones();
    }
    
    public void crearPanelBotones()
    {
    	panel.setBackground(colorPanelFondo);
    	
    	// Botones de movimientos
        JButton btnArriba = new JButton("▲");
        btnArriba.setFont(new Font("Arial", Font.BOLD, 42));
        btnArriba.setForeground(new Color(0, 0, 0));
        btnArriba.setBounds(100, 0, 90, 52);
        panel.add(btnArriba);
        btnArriba.setBackground(colorBotones);
        
        JButton btnDerecha = new JButton(" ►");
        btnDerecha.setForeground(new Color(0, 0, 0));
        btnDerecha.setFont(new Font("Arial", Font.BOLD, 42));
        btnDerecha.setBounds(200, 62, 90, 52);
        panel.add(btnDerecha);
        btnDerecha.setBackground(colorBotones);
        
        JButton btnIzquierda = new JButton("◄");
        btnIzquierda.setForeground(new Color(0, 0, 0));
        btnIzquierda.setFont(new Font("Arial", Font.BOLD, 42));
        btnIzquierda.setBounds(0, 62, 90, 52);
        panel.add(btnIzquierda);
        btnIzquierda.setBackground(colorBotones);
        
        JButton btnAbajo = new JButton("▼");
        btnAbajo.setForeground(new Color(0, 0, 0));
        btnAbajo.setFont(new Font("Arial", Font.BOLD, 42));
        btnAbajo.setBounds(100, 62, 90, 52);
        panel.add(btnAbajo);
        btnAbajo.setBackground(colorBotones);
        
        JButton btnReiniciar = new JButton("New Game");
        btnReiniciar.setFont(new Font("Segoe Print", Font.BOLD, 24));
        btnReiniciar.setBounds(50, 124, 200, 36);
        panel.add(btnReiniciar);
        btnReiniciar.setBackground(colorBotones);
    }
    
    public JPanel getPanelBotones()
    {
    	return panel;
    }

}
