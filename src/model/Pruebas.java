package model;

public class Pruebas {

	public static void main(String[] args) {
		
		Ficha f = new Ficha(7);
		Tablero t = new Tablero();
		Puntaje puntaje = new Puntaje();
		puntaje.calcularPuntaje(t);
		
		t.imprimir();
		puntaje.imprimir();
		System.out.println();
		
		
		System.out.println(t.moverDerecha());
		puntaje.calcularPuntaje(t);
		t.imprimir();
		puntaje.imprimir();
		
		System.out.println();
		System.out.println(t.moverIzquierda());
		puntaje.calcularPuntaje(t);
		t.imprimir();
		puntaje.imprimir();
		
		System.out.println();
		System.out.println(t.moverAbajo());
		puntaje.calcularPuntaje(t);
		t.imprimir();
		puntaje.imprimir();
		
		System.out.println();
		System.out.println(t.moverArriba());
		puntaje.calcularPuntaje(t);
		t.imprimir();
		puntaje.imprimir();
	}

}
