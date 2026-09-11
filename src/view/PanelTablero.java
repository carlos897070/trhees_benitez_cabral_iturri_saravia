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
    public static Color colorCasilla1 = new Color(12, 12, 128), 
    		colorCasilla2 = new Color(178, 12, 12), 
    		colorCasillaMultiplo3 = new Color(233, 233, 233);
    

    public PanelTablero() {
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.casillas = new JPanel[4][4];
        this.etiquetas = new JLabel[4][4];
        this.colorPanelFondo = VistaPrincipal.getColorFondo();
        this.colorCasillas = new Color(100, 100, 100);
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
                nuevo.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
                nuevo.setBounds(x, y, 80, 80);

                // Crear la etiqueta dentro del panel de la casilla
                JLabel ficha = new JLabel("", SwingConstants.CENTER);
                
                nuevo.add(ficha);
                casillas[fil][col] = nuevo;
                etiquetas[fil][col] = ficha; // Guardamos la referencia
                
                panel.add(nuevo); 
                
            }
        }
    }
    
    private void actualizarColorCasilla(JLabel label, JPanel panel)
    {
    	if(label.getText().isEmpty())
    	{
    		panel.setBackground(colorCasillas);
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    		return;
    	}
    	
    	if(label.getText().equals("1")) 
    		panel.setBackground(colorCasilla1);
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    	
    	if(label.getText().equals("2"))
    	{
    		panel.setBackground(colorCasilla2);
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    	}
    	if(Integer.parseInt(label.getText())%3 == 0)
    	{
    		panel.setBackground(colorCasillaMultiplo3);
    		label.setForeground(Color.BLACK);
    		label.setFont(new Font("Arial", Font.BOLD, 38));
    	}
    }

    // Método que llamará VistaPrincipal / Presenter para actualizar cada casilla
    public void actualizarCasilla(int fil, int col, int valor) {
        if (valor == 0) {
            etiquetas[fil][col].setText(""); // Vacía si es 0
        } else {
            etiquetas[fil][col].setText(String.valueOf(valor));
        }
        actualizarColorCasilla(etiquetas[fil][col], casillas[fil][col]);
    }

    public JPanel getPanelTablero() {
        return panel;
    }
}