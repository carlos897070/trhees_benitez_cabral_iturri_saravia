package model;

import java.util.Random;

public class Tablero {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;
	private static final int cantidadDeFichasIniciales = 9;
	
	
	private int[][] tab;
	Random random = new Random();
	
	public Tablero()
	{
		this.tab = new int[FILAS][COLUMNAS];
		iniciarTablero();
	}
	
	public void iniciarTablero()
	{
	    
	    int k = 0;

	    while(k < cantidadDeFichasIniciales)
	    {
	        int filaRandom = random.nextInt(FILAS);
	        int columnaRandom = random.nextInt(COLUMNAS);

	        if(posicionEstaVacia(filaRandom, columnaRandom))
	        {
	            int fichaRandom = random.nextInt(3) + 1;

	            tab[filaRandom][columnaRandom] = fichaRandom;
	            k++;
	        }
	    }
	}

	public void imprimir()
	{
		for(int fil = 0; fil < tab.length; fil++)
		{
			for(int col = 0; col < tab[0].length; col ++ )
			{
				if(col == tab[0].length -1)
					{
					System.out.print(tab[fil][col]);
					}
				else
				{
					System.out.print(tab[fil][col] + ", ");
				}
				
				
			}
			System.out.println();
		}
	}
	
	public int mostrarValor(int fila, int columna)
	{
		return tab[fila][columna];
	}
	
	public void cambiarValor(int fila, int columna, int nuevoValor)
	{
		tab[fila][columna] = nuevoValor;
	}
	
	private boolean posicionEstaVacia(int fila, int columna)
	{
	    return tab[fila][columna] == 0;
	}
	
	private int[] obtenerColumna(int columna)
	{
	    int[] arr = new int[tab.length];

	    for(int fila = 0; fila < tab.length; fila++)
	    {
	        arr[fila] = tab[fila][columna];
	    }

	    return arr;
	}
	
	private void guardarColumna(int columna, int[] arr)
	{
	    for(int fila = 0; fila < tab.length; fila++)
	    {
	        tab[fila][columna] = arr[fila];
	    }
	}
	
	private boolean desplazar(int[] arr, Direccion direccion) {

	    int inicio;
	    int fin;
	    int paso;
	    int sentido;
	    int desplazamientos = 0;

	    if (direccion == Direccion.DERECHA) {
	        inicio = arr.length - 2;
	        fin = -1;
	        paso = -1;
	        sentido = 1;
	        
	    } else {
	        inicio = 1;
	        fin = arr.length;
	        paso = 1;
	        sentido = -1;
	    }

	    for (int k = inicio; k != fin; k += paso) {

	        int vecino = k + sentido;

	        if (arr[k] != 0 && arr[vecino] == 0) {
	            arr[vecino] = arr[k];
	            arr[k] = 0;
	            desplazamientos++;
	        }

	        if (arr[k] == 1 && arr[vecino] == 2) {
	            arr[vecino] = arr[k] + arr[vecino];
	            arr[k] = 0;
	            desplazamientos++;
	        }

	        if (arr[k] == 2 && arr[vecino] == 1) {
	            arr[vecino] = arr[k] + arr[vecino];
	            arr[k] = 0;
	            desplazamientos++;
	        }

	        if (arr[k] != 0 && arr[k] == arr[vecino] &&
	            arr[k] % 3 == 0 &&
	            arr[vecino] % 3 == 0) {

	            arr[vecino] = arr[k] + arr[vecino];
	            arr[k] = 0;
	            desplazamientos++;
	        }
	    }
	    
	    return desplazamientos > 0;
	}
	
	public boolean moverDerecha() {

	    boolean seMovio = false;

	    for(int k = 0; k < tab.length; k++) {

	        if(desplazar(tab[k], Direccion.DERECHA))
	        {
	        	
	            seMovio = true;
	            
	        }
	    }
	    
	    if(seMovio)
	    {
	    	generarFicha(Direccion.DERECHA);
	    }
	    
	    return seMovio;
	}
	
	public void moverIzquierda() {
		
		for(int k = 0; k < tab.length; k++)
		{
			desplazar(tab[k], Direccion.IZQUIERDA);
		}
	}
	
	public void moverAbajo()
	{
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			desplazar(columna, Direccion.DERECHA);
			guardarColumna(k, columna);
			
		}
	}
	
	public void moverArriba()
	{
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			desplazar(columna, Direccion.IZQUIERDA);
			guardarColumna(k, columna);
			
		}
	}
	
	public int[] obtenerFila(int n)
	{
		return tab[n];
	}
	
	private enum Direccion {
	    IZQUIERDA,
	    DERECHA
	}
	
	public int getTamanioTablero(){
		return tab.length;
	}
	
	public void generarFicha(Direccion direccion)
	{
		if(direccion == Direccion.DERECHA)
		{
			int fichaRandom = random.nextInt(2) + 1;
			int[] columna = obtenerColumna(0);
			guardarFicha(columna, fichaRandom);
			guardarColumna(0, columna);
			
		}
	}
	
	private void guardarFicha(int[] arr, int ficha)
	{
		boolean seGuardo = false;
		int k = 0;
		
		while(k < arr.length && !seGuardo)
		{
			int posicionRandom = random.nextInt(arr.length);
			
			if(arr[posicionRandom] == 0)
			{
				arr[posicionRandom] = ficha;
				seGuardo = true;
			}
			k++;
		}
	}
}
