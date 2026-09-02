package model;

import java.util.Random;

public class Tablero {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;
	private static final int cantidadDeFichasIniciales = 9;
	
	
	private int[][] tab;
	private int siguienteFicha;
	Random random = new Random();
	
	public Tablero()
	{
		this.tab = new int[FILAS][COLUMNAS];
		iniciarTablero();
		generarSiguienteFicha();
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
	
	private void guardarFila(int fila, int[] arr)
	{
	    for(int columna = 0; columna < tab.length; columna++)
	    {
	        tab[fila][columna] = arr[columna];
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
	    	
	    	seMovio = desplazar(tab[k], Direccion.DERECHA) || seMovio;
	    }
	    
	    if(seMovio)
	    {
	    	int[] columna = obtenerColumna(0);
			guardarFicha(columna);
			guardarColumna(0, columna);
	    	generarSiguienteFicha();
	    }
	    
	    return seMovio;
	}
	
	public boolean moverIzquierda() {
		
		boolean seMovio = false;

	    for(int k = 0; k < tab.length; k++) {
	    	
	    	seMovio = desplazar(tab[k], Direccion.IZQUIERDA) || seMovio;
	    }
	    
	    if(seMovio)
	    {
	    	int[] columna = obtenerColumna(getTamanioTablero() - 1);
			guardarFicha(columna);
			guardarColumna(getTamanioTablero() - 1, columna);
	    	generarSiguienteFicha();
	    }
	    
	    return seMovio;
	}
	
	public boolean moverAbajo()
	{
		boolean seMovio = false;
		
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			seMovio = desplazar(columna, Direccion.DERECHA) || seMovio;
			guardarColumna(k, columna);
		}
		
		if(seMovio)
	    {
	    	int[] fila = obtenerFila(0);
			guardarFicha(fila);
			guardarFila(0, fila);
	    	generarSiguienteFicha();
	    }
		
		return seMovio;
	}
	
	public boolean moverArriba()
	{
		boolean seMovio = false;
		
		for(int k = 0; k < tab.length; k++)
		{
			int[] columna = obtenerColumna(k);
			seMovio = desplazar(columna, Direccion.IZQUIERDA) || seMovio;
			guardarColumna(k, columna);
		}
		
		if(seMovio)
	    {
	    	int[] fila = obtenerFila(getTamanioTablero() - 1);
			guardarFicha(fila);
			guardarFila(getTamanioTablero() - 1, fila);
	    	generarSiguienteFicha();
	    }
		
		return seMovio;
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
	
	private void generarSiguienteFicha() {
		
		this.siguienteFicha = random.nextInt(2) + 1;
	}
	
	public void ubicarFicha(Direccion direccion)
	{
		if(direccion == Direccion.DERECHA)
		{
			int[] columna = obtenerColumna(0);
			guardarFicha(columna);
			guardarColumna(0, columna);
			
		}
	}
	
	private void guardarFicha(int[] arr)
	{
		boolean seGuardo = false;
		
		while(!seGuardo)
		{
			int posicionRandom = random.nextInt(arr.length);
			
			if(arr[posicionRandom] == 0)
			{
				arr[posicionRandom] = this.siguienteFicha;
				seGuardo = true;
			}
		}
	}

	// Verifica si existen combinaciones validas entre dos fichas vecinas
    private boolean puedenCombinarse(int ficha1, int ficha2) {
        if ((ficha1 == 1 && ficha2 == 2) || (ficha1 == 2 && ficha2 == 1)) {
            return true;
        }
        if (ficha1 >= 3 && ficha1 == ficha2) {
            return true;
        }
        return false;
    }

	// Determina si el juego ha terminado. @return true si el tablero esta lleno y no hay movimientos posibles.
    public boolean esGameOver() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (tab[i][j] == 0) {
                    return false;
                }
            }
        }

		//Si el tablero esta lleno, verifico movimientos horizontales y verticales
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                int actual = tab[i][j];

                //Aca verifico el vecino de la derechinha
				if (j + 1 < COLUMNAS && puedenCombinarse(actual, tab[i][j + 1])) {
                    return false;
                }
				
				//Aca verifico el vecino de abajo
                if (i + 1 < FILAS && puedenCombinarse(actual, tab[i + 1][j])) {
                    return false;
                }
            }
        }
		//Si no hay ceros ni nada, entonces es game over
        return true;
    }
}
