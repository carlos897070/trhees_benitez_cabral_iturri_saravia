package model;

public class Puntaje {

	private int puntos;
	private static int mejorPuntaje = 0;
	
	public Puntaje() {
		
		this.puntos = 0;
	}
	
	public void calcularPuntaje(Tablero t) {
		
		int puntajeActual = 0;
		int tamanioTablero = t.getTamanioTablero();
		
		for (int fila = 0; fila < tamanioTablero; fila++) {
			for (int col = 0; col < tamanioTablero; col++) {
				puntajeActual += obtenerPuntajePorFicha(t.mostrarValor(fila, col));
			}
		}
		
		this.puntos = puntajeActual;
	}
	
	private int obtenerPuntajePorFicha(int ficha) {
		
		if (ficha < 3) return 0;
		
		return (int) Math.pow(3, (Math.log(ficha / 3.0) / Math.log(2)) + 1);
	}
	
	public int cargarMejorPuntaje()
	{
		if(this.getPuntos() == 0 || this.getPuntos() > mejorPuntaje)
			mejorPuntaje = this.getPuntos();
		
		return mejorPuntaje;
	}
	
	public void imprimir() {
		System.out.println("Puntaje: " + this.puntos);
	}

	public int getPuntos() {
        return this.puntos;
    }
}
