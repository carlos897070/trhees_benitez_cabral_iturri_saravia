package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanelBotones {
    
    private JPanel panelContenedor;
    private Color colorBotones;
    
    // Botones promovidos a atributos de la clase
    private JButton btnArriba;
    private JButton btnDerecha;
    private JButton btnIzquierda;
    private JButton btnAbajo;
    private JButton btnReiniciar;
    
    public PanelBotones() {
    	
        this.panelContenedor = new JPanel();
        this.panelContenedor.setLayout(null);
        this.panelContenedor.setOpaque(false);
        
        this.colorBotones = new Color(180, 40, 230);
        crearPanelBotones();
    }
    
    public void crearPanelBotones() {
        
        
        // Botones de movimientos
        btnArriba = new JButton("▲");
        btnArriba.setFont(new Font("Arial", Font.BOLD, 42));
        btnArriba.setForeground(new Color(0, 0, 0));
        btnArriba.setBounds(100, 0, 90, 52);
        btnArriba.setBackground(colorBotones);
        panelContenedor.add(btnArriba);
        
        btnDerecha = new JButton("►");
        btnDerecha.setForeground(new Color(0, 0, 0));
        btnDerecha.setFont(new Font("Arial", Font.BOLD, 42));
        btnDerecha.setBounds(200, 62, 90, 52);
        btnDerecha.setBackground(colorBotones);
        panelContenedor.add(btnDerecha);
        
        btnIzquierda = new JButton("◄");
        btnIzquierda.setForeground(new Color(0, 0, 0));
        btnIzquierda.setFont(new Font("Arial", Font.BOLD, 42));
        btnIzquierda.setBounds(0, 62, 90, 52);
        btnIzquierda.setBackground(colorBotones);
        panelContenedor.add(btnIzquierda);
        
        btnAbajo = new JButton("▼");
        btnAbajo.setForeground(new Color(0, 0, 0));
        btnAbajo.setFont(new Font("Arial", Font.BOLD, 42));
        btnAbajo.setBounds(100, 62, 90, 52);
        btnAbajo.setBackground(colorBotones);
        panelContenedor.add(btnAbajo);
        
        btnReiniciar = new JButton("New Game");
        btnReiniciar.setFont(new Font("Segoe Print", Font.BOLD, 24));
        btnReiniciar.setForeground(new Color(0, 0, 0));
        btnReiniciar.setBounds(50, 124, 200, 36);
        btnReiniciar.setBackground(colorBotones);
        panelContenedor.add(btnReiniciar);
    }
    
    public JPanel getPanelBotones() {
        return panelContenedor;
    }
    
    public void cambiarColorBotones(Color color)
    {
    	btnArriba.setBackground(color);
    	btnDerecha.setBackground(color);
    	btnIzquierda.setBackground(color);
    	btnAbajo.setBackground(color);
    	btnReiniciar.setBackground(color);
    }

    // getters para que el Presenter/Vista los pueda escuchar
    public JButton getBtnArriba() { return btnArriba; }
    public JButton getBtnDerecha() { return btnDerecha; }
    public JButton getBtnIzquierda() { return btnIzquierda; }
    public JButton getBtnAbajo() { return btnAbajo; }
    public JButton getBtnReiniciar() { return btnReiniciar; }

	public Color getColorBotones() {
		return colorBotones;
	}
	public void setColorBotones(Color nuevo) {
		colorBotones = nuevo;
	}
}