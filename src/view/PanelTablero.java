package view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Tablero;

public class PanelTablero {

    private JPanel[][] casillas;
    private JPanel panel;
    private Color colorPanelFondo, colorCasillas, colorBordes;
    

    public PanelTablero() {

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.casillas = new JPanel[4][4];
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

                casillas[fil][col] = nuevo;
                
                nuevo.setBackground(colorCasillas);
                
                nuevo.setBorder(
                	    BorderFactory.createLineBorder(colorBordes, 3)
                	);

                nuevo.setBounds(x, y, 80, 80);

                panel.add(nuevo);
            }
        }
    }
    
    /*public static void main(String[] args) {

        JFrame frame = new JFrame("Prueba Panel Tablero");

        frame.setBounds(100, 100, 500, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.getContentPane().setLayout(null);

        PanelTablero tablero = new PanelTablero();

        tablero.getPanel().setBounds(50, 50, 350, 350);

        frame.getContentPane().add(tablero.getPanel());

        frame.setVisible(true);
    }*/
    
    public void iniciarTablero()
    {
    	Tablero nuevoTablero = new Tablero();
    	
    	for (int fil = 0; fil < nuevoTablero.getTamanioTablero(); fil++)
    	{
    		for (int col = 0; col < nuevoTablero.getTamanioTablero(); col++)
    		{
    			String valor = String.valueOf(nuevoTablero.mostrarValor(fil, col));
    			
    			JLabel ficha = new JLabel(valor);
    			ficha.setFont(new Font("Arial", Font.BOLD, 55));
    			ficha.setForeground(Color.WHITE);
    			
    			
    			casillas[fil][col].add(ficha);
    		}
    	}
    }

    public JPanel getPanel() {
        return panel;
    }
    
}