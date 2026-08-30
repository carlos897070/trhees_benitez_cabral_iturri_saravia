package model;

public class Pruebas {

	public static void main(String[] args) {
		
		Ficha f = new Ficha(7);
		Tablero t = new Tablero();
		
		t.cambiarValor(1, 0, 3);
		t.cambiarValor(1, 1, 3);
		t.cambiarValor(1, 2, 6);
		t.cambiarValor(1, 3, 0);
		
		t.imprimir();
		System.out.println();
		
		t.desplazarDerecha(t.obtenerFila(1));
		t.imprimir();
		
		System.out.println();
		t.desplazarDerecha(t.obtenerFila(1));
		t.imprimir();
		
		System.out.println();
		t.desplazarDerecha(t.obtenerFila(1));
		t.imprimir();
	}

}
