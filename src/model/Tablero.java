package model;

import java.util.Random;

public class Tablero {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;
	private static final int cantidadDeFichasIniciales = 9;
	
	
	private int[][] tab;
	
	public Tablero()
	{
		this.tab = new int[FILAS][COLUMNAS];
		iniciarTablero();
	}
	
	public void iniciarTablero()
	{
	    Random random = new Random();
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
	
	private void desplazarDerecha(int[] arr)
	{
		
		for(int k = arr.length-2; k >= 0; k--)
		{
			if(arr[k+1] == 0) {
				
				arr[k+1] = arr[k];
				arr[k] = 0;
				
			}
			if(arr[k] == 1 && arr[k+1] == 2)
			{
				arr[k+1] = arr[k] + arr[k+1];
				arr[k] = 0;
			}
			
			if(arr[k] == 2 && arr[k+1] == 1)
			{
				arr[k+1] = arr[k] + arr[k+1];
				arr[k] = 0;
			}
			
			if( (arr[k] == arr[k+1]) && arr[k]%3 == 0 && arr[k+1]%3 == 0 )
			{
				arr[k+1] = arr[k] + arr[k+1];
				arr[k] = 0;
			}
		}
	}
	
	private void desplazarIzquierda(int[] arr)
	{
		
		for(int k = 1; k < arr.length; k++)
		{
			if(arr[k-1] == 0) {
				
				arr[k-1] = arr[k];
				arr[k] = 0;
				
			}
			
			if(arr[k] == 1 && arr[k-1] == 2)
			{
				arr[k-1] = arr[k] + arr[k-1];
				arr[k] = 0;
			}
			
			if(arr[k] == 2 && arr[k-1] == 1)
			{
				arr[k-1] = arr[k] + arr[k-1];
				arr[k] = 0;
			}
			
			if( (arr[k] == arr[k-1]) && arr[k]%3 == 0 && arr[k-1]%3 == 0 )
			{
				arr[k-1] = arr[k] + arr[k-1];
				arr[k] = 0;
			}
		}
	}
	
	public void moverDerecha() {
		
		for(int k = 0; k < tab.length; k++)
		{
			desplazarDerecha(tab[k]);
		}
	}
	
	public void moverIzquierda() {
		
		for(int k = 0; k < tab.length; k++)
		{
			desplazarIzquierda(tab[k]);
		}
	}
	
	public void moverAbajo()
	{
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			desplazarDerecha(columna);
			guardarColumna(k, columna);
			
		}
	}
	
	public void moverArriba()
	{
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			desplazarIzquierda(columna);
			guardarColumna(k, columna);
			
		}
	}
	
	public int[] obtenerFila(int n)
	{
		return tab[n];
	}
	
	public int getTamanioTablero(){
		return tab.length;
	}
}
