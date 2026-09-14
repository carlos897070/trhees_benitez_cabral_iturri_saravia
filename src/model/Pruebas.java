package model;

public class Pruebas {

    public static void main(String[] args) {
        Tablero tablero = new Tablero();
        Puntaje puntaje = new Puntaje();
        
        puntaje.calcularPuntaje(tablero);
        tablero.imprimir();
        puntaje.imprimir();
        System.out.println();

        tablero.moverDerecha();
        puntaje.calcularPuntaje(tablero);
        tablero.imprimir();
        puntaje.imprimir();
        System.out.println();
        
        tablero.moverDerecha();
        puntaje.calcularPuntaje(tablero);
        tablero.imprimir();
        puntaje.imprimir();
        System.out.println();
        
        tablero.moverDerecha();
        puntaje.calcularPuntaje(tablero);
        tablero.imprimir();
        puntaje.imprimir();
        System.out.println();
        
        // --- CASO 1: Combinación vertical de 1 y 2 en el borde superior ---
        System.out.println("=== CASO 1: Hay una posicion vacia ===");
        int[][] matriz1 = {
            {0, 2, 2, 2},
            {2, 2, 2, 2},
            {2, 2, 2, 2},
            {3, 2, 2, 2}
        };
        cargarMatriz(tablero, matriz1);
        tablero.imprimir();
        tablero.actualizarJugadasSugeridas();
        System.out.println("¿Es Game Over? (Debe ser FALSE porque existe una posicion vacia): " + tablero.esGameOver());
        int[] jugada = tablero.obtenerJugadaSugerida();
        if(jugada != null)
        	System.out.println("Jugada Sugerida: (" + jugada[0] + "," + jugada[1] + ") y (" + jugada[2] + "," + jugada[3] + ")");
        System.out.println();


        // --- CASO 2: Combinación vertical de 3 y 3 en el borde superior ---
        System.out.println("=== CASO 2: Hay dos 3 verticales arriba para juntar ===");
        int[][] matriz2 = {
            {2, 2, 2, 2},
            {2, 2, 2, 2},
            {2, 3, 2, 2},
            {2, 3, 2, 2}
        };
        cargarMatriz(tablero, matriz2);
        tablero.imprimir();
        tablero.actualizarJugadasSugeridas();
        System.out.println("¿Es Game Over? (Debe ser FALSE porque los 3 de arriba se combinan): " + tablero.esGameOver());
        jugada = tablero.obtenerJugadaSugerida();
        System.out.println("Jugada Sugerida: (" + jugada[0] + "," + jugada[1] + ") y (" + jugada[2] + "," + jugada[3] + ")");
        System.out.println();


        // --- CASO 3: Combinación vertical de 6 y 6 en el borde superior ---
        System.out.println("=== CASO 3: Hay dos 6 horizontales para juntar ===");
        int[][] matriz3 = {
            {2, 3, 2, 2},
            {2, 2, 2, 2},
            {2, 2, 6, 6},
            {2, 2, 3, 2}
        };
        cargarMatriz(tablero, matriz3);
        tablero.imprimir();
        tablero.actualizarJugadasSugeridas();
        System.out.println("¿Es Game Over? (Debe ser FALSE porque los 6 de arriba se combinan): " + tablero.esGameOver());
        jugada = tablero.obtenerJugadaSugerida();
        System.out.println("Jugada Sugerida: (" + jugada[0] + "," + jugada[1] + ") y (" + jugada[2] + "," + jugada[3] + ")");
        System.out.println();


        // --- CASO 4: Combinación vertical de 12 y 12 en el borde superior ---
        System.out.println("=== CASO 4: Hay dos 12 verticales arriba para juntar ===");
        int[][] matriz4 = {
            {2, 2, 2, 2},
            {2, 2, 2, 2},
            {2, 2, 2, 12},
            {2, 2, 2, 12}
        };
        cargarMatriz(tablero, matriz4);
        tablero.imprimir();
        tablero.actualizarJugadasSugeridas();
        System.out.println("¿Es Game Over? (Debe ser FALSE porque los 12 de arriba se combinan): " + tablero.esGameOver());
        jugada = tablero.obtenerJugadaSugerida();
        System.out.println("Jugada Sugerida: (" + jugada[0] + "," + jugada[1] + ") y (" + jugada[2] + "," + jugada[3] + ")");
        System.out.println();


        // --- CASO 5: Todo lleno de 2 (Bloqueado) ---
        System.out.println("=== CASO 5: Tablero lleno de 2 (Bloqueado) ===");
        int[][] matrizBloqueada = {
            {2, 2, 2, 2},
            {2, 2, 2, 2},
            {2, 2, 2, 2},
            {2, 2, 3, 2}
        };
        cargarMatriz(tablero, matrizBloqueada);
        tablero.imprimir();
        tablero.actualizarJugadasSugeridas();
        System.out.println("¿Es Game Over? (Debe ser TRUE porque no hay espacios y los 2 no se juntan): " + tablero.esGameOver());
        
        
    }

    // Método auxiliar para volcar una matriz de prueba al tablero
    private static void cargarMatriz(Tablero tablero, int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                tablero.cambiarValor(i, j, datos[i][j]);
            }
        }
    }
}