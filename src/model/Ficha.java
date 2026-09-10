package model;

import java.util.Random;

public class Ficha {

	private int numero;
	private static final Random random = new Random();
	
	public Ficha()
	{
		this.numero = random.nextInt(3) + 1;
	}
	
	public Ficha(int numero)
	{
		this.numero = numero;
	}
	
	public boolean sePuedeCombinarCon(Ficha ficha) {
		
		if (ficha == null) return false;
    	
    	return (this.numero == 1 && ficha.esIgual(2))
    			|| (this.numero == 2 && ficha.esIgual(1))
    			|| (this.esMultiploDeTres() && this.esIgual(ficha));
    	
	}
	
	public void combinarFichaCon(Ficha ficha) {
		if (ficha == null) {
			return;
		}
		this.numero += ficha.getNumero();
	}

	public boolean esIgual(Ficha ficha) {
        if (ficha == null) {
            return false;
        }
        return this.esIgual(ficha.getNumero());
    }
    
    public boolean esIgual(int ficha) {
        return this.numero == ficha;
    } 

	// Version anterior: se dejaba duplicada la comparacion numerica. 
	// Se refactorizo arriba para delegar en esIgual(int) y evitar redundancia.
	/*public boolean esIgual(Ficha ficha) {
		if (ficha == null) {
			return false;
		}
		return this.numero == ficha.getNumero();
	}
	
	public boolean esIgual(int ficha) {
		return this.numero == ficha;
	}
	*/

	public boolean esMultiploDeTres() {
		return this.numero % 3 == 0;
	}
	
	public void setNumero(int num) {
		this.numero = num;
	}
	
	public int getNumero() {
		return numero;
	}
}
