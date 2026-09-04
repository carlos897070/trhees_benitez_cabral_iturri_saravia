package model;

import java.util.Random;

public class Tablero {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;
	private static final int CANTIDAD_FICHAS_INICIALES = 9;
	
	
	private int[][] tablero;
	private int siguienteFicha;
	
	private int[] fichaSugerida_1 = new int [2];
	private int[] fichaSugerida_2 = new int [2];
	
	Random random = new Random();
	
	public Tablero()
	{
		this.tablero = new int[FILAS][COLUMNAS];
		iniciarTablero();
		generarSiguienteFicha();
		esGameOver();
	}
	
	public void iniciarTablero()
	{
	    
	    int k = 0;

	    while(k < CANTIDAD_FICHAS_INICIALES)
	    {
	        int filaRandom = random.nextInt(FILAS);
	        int columnaRandom = random.nextInt(COLUMNAS);

	        if(posicionEstaVacia(filaRandom, columnaRandom))
	        {
	            int fichaRandom = random.nextInt(3) + 1;

	            tablero[filaRandom][columnaRandom] = fichaRandom;
	            k++;
	        }
	    }
	}

	public void imprimir()
	{
		for(int fil = 0; fil < tablero.length; fil++)
		{
			for(int col = 0; col < tablero[0].length; col ++ )
			{
				if(col == tablero[0].length -1)
					{
					System.out.print(tablero[fil][col]);
					}
				else
				{
					System.out.print(tablero[fil][col] + ", ");
				}
			}
			
			System.out.println();
		}
	}
	
	public int mostrarValor(int fila, int columna)
	{
		return tablero[fila][columna];
	}
	
	public void cambiarValor(int fila, int columna, int nuevoValor)
	{
		tablero[fila][columna] = nuevoValor;
	}
	
	private boolean posicionEstaVacia(int fila, int columna)
	{
	    return tablero[fila][columna] == 0;
	}
	
	private int[] obtenerColumna(int columna)
	{
	    int[] arr = new int[tablero.length];

	    for(int fila = 0; fila < tablero.length; fila++)
	    {
	        arr[fila] = tablero[fila][columna];
	    }

	    return arr;
	}
	
	private void guardarColumna(int columna, int[] arr)
	{
	    for(int fila = 0; fila < tablero.length; fila++)
	    {
	        tablero[fila][columna] = arr[fila];
	    }
	}
	
	private void guardarFila(int fila, int[] arr)
	{
	    for(int columna = 0; columna < tablero.length; columna++)
	    {
	        tablero[fila][columna] = arr[columna];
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

	    for(int k = 0; k < tablero.length; k++) {
	    	
	    	seMovio = desplazar(tablero[k], Direccion.DERECHA) || seMovio;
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

	    for(int k = 0; k < tablero.length; k++) {
	    	
	    	seMovio = desplazar(tablero[k], Direccion.IZQUIERDA) || seMovio;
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
		
		for(int k = 0; k < tablero.length; k++)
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
		
		for(int k = 0; k < tablero.length; k++)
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
		return tablero[n];
	}
	
	private enum Direccion {
	    IZQUIERDA,
	    DERECHA
	}
	
	public int getTamanioTablero(){
		return tablero.length;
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
		boolean seGuardo = true;
		
		for(int pos = 0; pos < arr.length; pos++)
		{
			seGuardo = seGuardo && arr[pos] != 0;
		}
		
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
    	
    	boolean puedenCombinarse = false;
    	
    	puedenCombinarse = puedenCombinarse || (ficha1 == 1 && ficha2 == 2)
    			|| (ficha1 == 2 && ficha2 == 1) || (ficha1 >= 3 && ficha1 == ficha2);
    	
        return puedenCombinarse;
    }

	// Determina si el juego ha terminado. @return true si el tablero esta lleno y no hay movimientos posibles.
    public boolean esGameOver() {
    	
		//verifico movimientos posibles horizontales y verticales
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
            	
                int actual = tablero[i][j];
                
                //Aca verifico el vecino de la derechinha
				if (j + 1 < COLUMNAS && puedenCombinarse(actual, tablero[i][j + 1])) {
					
					guardarJugadaSugerida(i, j, i, j+1);
                    return false;
                }

				//Aca verifico el vecino de abajo
                if (i + 1 < FILAS && puedenCombinarse(actual, tablero[i + 1][j])) {
                	
                	guardarJugadaSugerida(i, j, i+1, j);
                    return false;
                }
            }
        }
        
        // Si no existe una jugada sugerida 
        guardarJugadaSugerida(-1,-1,-1,-1);
     
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (tablero[i][j] == 0) {
                    return false;
                }
            }
        }

		//Si no hay ceros ni movimientos posibles, entonces es game over
        return true;
    }
    
    private void guardarJugadaSugerida(int fila1, int col1, int fila2, int col2) {
    	
    	this.fichaSugerida_1[0] = fila1;
    	this.fichaSugerida_1[1] = col1;
    	
    	this.fichaSugerida_2[0] = fila2;
    	this.fichaSugerida_2[1] = col2;
    }
    
    public int[] obtenerJugadaSugerida() {
    	int[] jugadaSugerida = new int[4];
    	
    	jugadaSugerida[0] = this.fichaSugerida_1[0];
    	jugadaSugerida[1] = this.fichaSugerida_1[1];
    	jugadaSugerida[2] = this.fichaSugerida_2[0];
    	jugadaSugerida[3] = this.fichaSugerida_2[1];
    	
    	return jugadaSugerida;
    }
}
