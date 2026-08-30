package model;

public class Pruebas {

	public static void main(String[] args) {
		
		Ficha f = new Ficha(7);
		Tablero t = new Tablero();
		
		t.imprimir();
		System.out.println();
		t.desplazarDerecha(t.obtenerFila(1));
		t.imprimir();
	}

}
