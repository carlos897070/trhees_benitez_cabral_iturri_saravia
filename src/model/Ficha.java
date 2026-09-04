package model;

import java.util.Random;

public class Ficha {

	private int numero;
	
	public Ficha()
	{
		Random random = new Random();
		
		this.numero = random.nextInt(3) + 1;
	}
	
	public boolean sePuedeCombinarCon(Ficha ficha) {
		if (ficha == null) return false;

		boolean puedenCombinarse = false;
    	
    	puedenCombinarse = puedenCombinarse || (this.numero == 1 && ficha.esIgual(2))
    			|| (this.numero == 2 && ficha.esIgual(1))
    			|| (this.esMultiploDeTres() && this.esIgual(ficha));
    	
        return puedenCombinarse;
	}
	
	public void combinarFichaCon(Ficha ficha) {
		this.numero += ficha.getNumero();
	}
	
	public boolean esIgual(Ficha ficha) {
		return this.numero == ficha.getNumero();
	}
	
	public boolean esIgual(int ficha) {
		return this.numero == ficha;
	}
	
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
