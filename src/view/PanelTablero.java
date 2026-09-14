package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class PanelTablero {

    private JPanel panelContenedor;
    private JPanel[][] casillas;
    private JLabel[][] etiquetas; // Guardamos las etiquetas para actualizar su texto
    private Color colorBordes;
    private int interruptor;
    private int tiempoParpadeo;
    public static Color colorCasilla1 = new Color(80, 50, 220), 
    		colorCasilla2 = new Color(240, 30, 100), 
    		colorCasillaMultiplo3 = new Color(0, 220, 230),
			colorCasillaVacia = new Color(30, 45, 65);
    

    public PanelTablero() {
        this.panelContenedor = new JPanel();
        this.panelContenedor.setLayout(null);
        this.panelContenedor.setOpaque(false);
        
        this.casillas = new JPanel[4][4];
        this.etiquetas = new JLabel[4][4];
        this.colorBordes = new Color(2, 12, 12);
        
        crearTablero();
    }

    private void crearTablero() {
    	
        for (int fil = 0; fil < 4; fil++) {
            for (int col = 0; col < 4; col++) {

                int x = col * 90;
                int y = fil * 90;

                JPanel nuevo = new JPanel();
                nuevo.setBounds(x, y, 80, 80);

                // Crear la etiqueta dentro del panel de la casilla
                JLabel ficha = new JLabel("", SwingConstants.CENTER);
                
                nuevo.add(ficha);
                casillas[fil][col] = nuevo;
                etiquetas[fil][col] = ficha; // Guardamos la referencia
                
                panelContenedor.add(nuevo); 
                
            }
        }
    }
    
    private void actualizarColorCasilla(JLabel label, JPanel panel,
    		Color colorCasillaVacia, Color colorCasilla1, Color colorCasilla2, Color colorCasillaMultiplo3)
    {
    	
    	/*.Fondo casillas
		 * .Bordes casillas
		 * .Color fuente label
		 * .Tipo fuente
		 * */
    	
    	if(label.getText().isEmpty())
    	{
    		panel.setBackground(colorCasillaVacia);
    		panel.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    		
    		return;
    	}
    	
    	if(label.getText().equals("1")) 
    		panel.setBackground(colorCasilla1);
    		panel.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    	
    	if(label.getText().equals("2"))
    	{
    		panel.setBackground(colorCasilla2);
    		panel.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
    		label.setForeground(Color.WHITE);
    		label.setFont(new Font("Arial", Font.BOLD, 36));
    	}
    	if(Integer.parseInt(label.getText())%3 == 0)
    	{
    		panel.setBackground(colorCasillaMultiplo3);
    		panel.setBorder(BorderFactory.createLineBorder(colorBordes, 3));
    		label.setForeground(Color.BLACK);
    		label.setFont(new Font("Arial", Font.BOLD, 38));
    	}
    }
    
    public void cambiarColorCasillas(JPanel[][] panel, JLabel[][] label, 
    		Color colorCasillaVacia, Color colorCasilla1, Color colorCasilla2, Color colorCasillaMultiplo3)
    {
    	for (int fil = 0; fil < 4; fil++) {
    		for (int col = 0; col < 4; col++) {
    			
    			actualizarColorCasilla(label[fil][col], panel[fil][col],
    					colorCasillaVacia, colorCasilla1, colorCasilla2, colorCasillaMultiplo3);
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
        actualizarColorCasilla(etiquetas[fil][col], casillas[fil][col], colorCasillaVacia,
        		colorCasilla1, colorCasilla2, colorCasillaMultiplo3);
        
    }

    public JPanel getPanelTablero() {
        return panelContenedor;
    }
    
    public JPanel[][] getCasillas()
    {
    	return casillas;
    }
    
    public JLabel[][] getEtiquetas()
    {
    	return etiquetas;
    }

	public void prenderCasillasJugadaSugerida(int fil1, int col1, int fil2, int col2) {
		
		interruptor = 0;
		tiempoParpadeo = 0;
		
		int delay = 500;
		
		Timer nuevo = new Timer(delay, null);
		
		ActionListener parpadeo = new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				if(interruptor == 0)
				{
					casillas[fil1][col1].setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
					casillas[fil2][col2].setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
					interruptor = 1;
					
				}else
				{
					casillas[fil1][col1].setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
					casillas[fil2][col2].setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
					interruptor = 0;
				}
				tiempoParpadeo++;
				
				if(tiempoParpadeo == 4) nuevo.stop();
			}
		};
		nuevo.addActionListener(parpadeo);
		nuevo.start();
	}
    
}