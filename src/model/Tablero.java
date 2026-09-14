package model;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Tablero {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;
	private static final int CANTIDAD_FICHAS_INICIALES = 9;
	
	
	private Ficha[][] tablero;
	private Ficha siguienteFicha;
	
	// Controla la siguiente jugada sugerida que se debe mostrar
	private int nroJugadaSugerida = 0;
	
	private Map<Integer,int[]> jugadasSugeridas;
	
	private static Random random = new Random();
	
	public Tablero()
	{
		this.tablero = new Ficha[FILAS][COLUMNAS];
		this.jugadasSugeridas = new HashMap<>();
		
		iniciarTablero();
		generarSiguienteFicha();
		guardarJugadasSugeridas();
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
	            Ficha fichaRandom = new Ficha();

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
				if(col == tablero[0].length -1) {
					if (tablero[fil][col] != null) System.out.print(tablero[fil][col].getNumero());
					else System.out.print(0);
				}
				else {
					if (tablero[fil][col] != null) System.out.print(tablero[fil][col].getNumero() + ", ");
					else System.out.print(0 + ", ");
				}
			}
			
			System.out.println();
		}
	}
	
	public int mostrarValor(int fila, int columna)
	{
		if (tablero[fila][columna] == null) return 0;
		return tablero[fila][columna].getNumero();
	}
	
	public void cambiarValor(int fila, int columna, int nuevoValor)
	{
		if(nuevoValor == 0)
	    {
	        tablero[fila][columna] = null;
	    }
	    else
	    {
	        tablero[fila][columna] = new Ficha(nuevoValor);
	    }
	}
	
	private boolean posicionEstaVacia(int fila, int columna)
	{
	    return tablero[fila][columna] == null;
	}
	
	private Ficha[] obtenerColumna(int columna)
	{
	    Ficha[] arr = new Ficha[tablero.length];

	    for(int fila = 0; fila < tablero.length; fila++)
	    {
	        arr[fila] = tablero[fila][columna];
	    }

	    return arr;
	}
	
	private void guardarColumna(int columna, Ficha[] arr)
	{
	    for(int fila = 0; fila < tablero.length; fila++)
	    {
	        tablero[fila][columna] = arr[fila];
	    }
	}
	
	private void guardarFila(int fila, Ficha[] arr)
	{
	    for(int columna = 0; columna < tablero.length; columna++)
	    {
	        tablero[fila][columna] = arr[columna];
	    }
	}
	
	private boolean desplazar(Ficha[] arr, Direccion direccion) {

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

	        if (arr[k] != null && arr[vecino] == null) {

	            arr[vecino] = arr[k];
	            arr[k] = null;
	            desplazamientos++;

	        }
	        if (arr[k] != null && arr[k].sePuedeCombinarCon(arr[vecino])) {

	            arr[vecino].combinarFichaCon(arr[k]);
	            arr[k] = null;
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
	    	Ficha[] columna = obtenerColumna(0);
			guardarSiguienteFicha(columna);
			guardarColumna(0, columna);
	    	generarSiguienteFicha();
	    	actualizarJugadasSugeridas();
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
	    	Ficha[] columna = obtenerColumna(getTamanioTablero() - 1);
			guardarSiguienteFicha(columna);
			guardarColumna(getTamanioTablero() - 1, columna);
	    	generarSiguienteFicha();
	    	actualizarJugadasSugeridas();
	    }
	    
	    return seMovio;
	}
	
	public boolean moverAbajo()
	{
		boolean seMovio = false;
		
		for(int k = 0; k < tablero.length; k++)
		{
			Ficha[] columna = obtenerColumna(k);
			seMovio = desplazar(columna, Direccion.DERECHA) || seMovio;
			guardarColumna(k, columna);
		}
		
		if(seMovio)
	    {
	    	Ficha[] fila = obtenerFila(0);
			guardarSiguienteFicha(fila);
			guardarFila(0, fila);
	    	generarSiguienteFicha();
	    	actualizarJugadasSugeridas();
	    }
		
		return seMovio;
	}
	
	public boolean moverArriba()
	{
		boolean seMovio = false;
		
		for(int k = 0; k < tablero.length; k++)
		{
			Ficha[] columna = obtenerColumna(k);
			seMovio = desplazar(columna, Direccion.IZQUIERDA) || seMovio;
			guardarColumna(k, columna);
		}
		
		if(seMovio)
	    {
	    	Ficha[] fila = obtenerFila(getTamanioTablero() - 1);
			guardarSiguienteFicha(fila);
			guardarFila(getTamanioTablero() - 1, fila);
	    	generarSiguienteFicha();
	    	actualizarJugadasSugeridas();
	    }
		
		return seMovio;
	}
	
	public Ficha[] obtenerFila(int n)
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
	
	public int generarSiguienteFicha() {
		
		this.siguienteFicha = new Ficha();
		return this.siguienteFicha.getNumero();
}
	
	private void guardarSiguienteFicha(Ficha[] arr)
	{
		boolean estaLleno = true;
		
		for(int pos = 0; pos < arr.length; pos++)
		{
			estaLleno = estaLleno && arr[pos] != null;
		}
		
		while(!estaLleno)
		{
			int posicionRandom = random.nextInt(arr.length);
			
			if(arr[posicionRandom] == null)
			{
				arr[posicionRandom] = this.siguienteFicha;
				estaLleno = true;
			}
		}
	}

	// Determina si el juego ha terminado. Si no hay jugada sugeria o no hay espacios es game over
    public boolean esGameOver() {
    	
    	if (jugadasSugeridas.size() > 0) return false;
    	
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
            	
                Ficha actual = tablero[i][j];
                
                if (actual == null) return false;
            }
        }

        return true;
    }
    
    private void guardarJugadasSugeridas() {
    	
    	int nroJugada = 0;
    	
    	for (int fil = 0; fil < FILAS; fil++) {
            for (int col = 0; col < COLUMNAS; col++) {
            	
                Ficha actual = tablero[fil][col];
                
                if (actual != null) {
                	
                	// Verificar si existen combinaciones horizontales
    				if (col + 1 < COLUMNAS && actual.sePuedeCombinarCon(tablero[fil][col + 1])) {
    					
    					int[] jugadaSugerida = {fil, col, fil, col+1};
    					this.jugadasSugeridas.put(nroJugada, jugadaSugerida);
    					nroJugada++;
                    }

    				// Verificar si existen combinaciones verticales
                    if (fil + 1 < FILAS && actual.sePuedeCombinarCon(tablero[fil + 1][col])) {
                    	
                    	int[] jugadaSugerida = {fil, col, fil + 1, col};
    					this.jugadasSugeridas.put(nroJugada, jugadaSugerida);
    					nroJugada++;
                    }
                }
            }
        }
    }
    
    public int[] obtenerJugadaSugerida() {
    	
    	if(jugadasSugeridas.isEmpty())
    	{
    		return null;
    	}
    	
    	int[] jugadaSugerida;
    	
    	if(jugadasSugeridas.get(nroJugadaSugerida) != null)
    	{
    		jugadaSugerida = jugadasSugeridas.get(nroJugadaSugerida);
    		nroJugadaSugerida++;
    	}else {
    		
    		nroJugadaSugerida = 0;
    		jugadaSugerida = jugadasSugeridas.get(nroJugadaSugerida);
    		nroJugadaSugerida++;
    	}
    	
    	return jugadaSugerida;
    	
    }
    
    public void actualizarJugadasSugeridas()
    {
    	nroJugadaSugerida = 0;
    	this.jugadasSugeridas.clear();
    	guardarJugadasSugeridas();
    }

	public void reiniciarTablero() {
		
    this.tablero = new Ficha[FILAS][COLUMNAS];
    iniciarTablero();
    generarSiguienteFicha();
    actualizarJugadasSugeridas();
    
    
	}
}
