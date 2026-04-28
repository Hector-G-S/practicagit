package TresRalla;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class TresEnRatlla {

    // Representacion lineal del tablero (3x3 = 9 casillas)
    private static char[] tablero = {'-', '-', '-', '-', '-', '-', '-', '-', '-'};
    
    // Listas dinamicas para almacenar que posiciones ocupa cada jugador
    private static ArrayList<Integer> fichasJ1 = new ArrayList<>();
    private static ArrayList<Integer> fichasJ2 = new ArrayList<>();
    
    // Definicion de las 8 combinaciones posibles para ganar (filas, columnas y diagonales)
    private static final List<List<Integer>> COMBINACIONES_GANADORAS = Arrays.asList(
        Arrays.asList(0, 1, 2), Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8), // Horizontales
        Arrays.asList(0, 3, 6), Arrays.asList(1, 4, 7), Arrays.asList(2, 5, 8), // Verticales
        Arrays.asList(0, 4, 8), Arrays.asList(2, 4, 6)                         // Diagonales
    );

    // Escaner para leer la entrada del teclado
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int torn = 1; // Contador de turnos
        boolean jocAcabat = false; // Bandera para controlar el bucle del juego

        System.out.println("JUEGO DE TRES EN RALLA");
        System.out.println("Regla: Al poner la 4ta ficha, desaparece la más antigua.");

        // Bucle principal: se ejecuta mientras nadie haya ganado
        while (!jocAcabat) {
            mostrarTablero(); // Dibuja el tablero actual
            
            // Determina si el turno es del Jugador 1 (impar) o Jugador 2 (par)
            int numJugador = (torn % 2 != 0) ? 1 : 2;
            char marca = (numJugador == 1) ? 'x' : 'o';
            // Selecciona la lista de fichas que corresponde al jugador actual
            ArrayList<Integer> listaActual = (numJugador == 1) ? fichasJ1 : fichasJ2;

            System.out.println("\nJugador " + numJugador + " (" + marca + "), entra fila,col (Formato: 1,2): ");
            int pos = pedirPosicion(); // Llama al metodo para obtener el indice (0-8)

            // Valida que la posicion sea correcta y la casilla este vacia
            if (pos != -1 && tablero[pos] == '-') {
                
                // REGLA DE LAS 3 FICHAS: Si ya tiene 3, hay que mover la mas antigua
                if (listaActual.size() == 3) {
                    // .remove(0) extrae el primer elemento añadido (el mas viejo)
                    int antigua = listaActual.remove(0); 
                    tablero[antigua] = '-'; // Borra físicamente la ficha vieja del tablero
                    System.out.println("Ficha en posición " + (antigua + 1) + " eliminada por ser la más antigua.");
                }
                
                listaActual.add(pos); // Añade la nueva posición al historial del jugador
                tablero[pos] = marca; // Dibuja la nueva ficha en el tablero

                // Verifica si con este movimiento el jugador ha completado una combinacion ganadora
                if (verificarVictoria(listaActual)) {
                    mostrarTablero(); // Muestra el estado final
                    System.out.println("\n------------Fin del Juego-----------");
                    System.out.println("El Ganador es el Jugador " + numJugador);
                    jocAcabat = true; // Rompe el bucle
                } else {
                    torn++; // Si no hay victoria, pasa al siguiente turno
                }
            } else {
                // Mensaje de error si la entrada no es valida o la casilla esta ocupada
                System.out.println("ERROR: Casilla ocupada o invalida. Intenta de nuevo.");
            }
        }
    }


    // Dibuja el array de 9 posiciones como un cuadrado de 3x3
    public static void mostrarTablero() {
        System.out.println("\n  1 2 3"); // Numeros de columna
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.print((i / 3 + 1) + " "); // Numero de fila (1, 2 o 3)
            System.out.print(tablero[i] + " "); // Contenido de la casilla
            if (i % 3 == 2) System.out.println(); // Salto de línea cada 3 elementos
        }
    }

    // Traduce la entrada "fila,columna" a un indice del 0 al 8
    public static int pedirPosicion() {
        try {
            String[] partes = sc.nextLine().split(","); // Divide la entrada por la coma
            int f = Integer.parseInt(partes[0].trim()) - 1; // Convierte fila a base 0
            int c = Integer.parseInt(partes[1].trim()) - 1; // Convierte columna a base 0
            
            // Verifica que los numeros esten entre 1 y 3
            if (f >= 0 && f < 3 && c >= 0 && c < 3) {
                return (f * 3) + c; // Formula para convertir 2D a indice lineal
            }
        } catch (Exception e) {
            // Si hay error en el formato (letras, falta coma, etc.), no hace nada
        }
        return -1; // Retorna -1 si la entrada fue inválida
    }

    // Comprueba si el jugador actual tiene una combinacion ganadora
    public static boolean verificarVictoria(ArrayList<Integer> fichasJugador) {
        // Itera sobre cada una de las 8 listas de COMBINACIONES_GANADORAS
        for (List<Integer> combo : COMBINACIONES_GANADORAS) {
            // containsAll comprueba si TODAS las posiciones de 'combo' estan en 'fichasJugador'
            if (fichasJugador.containsAll(combo)) {
                return true; // Si las tiene todas, hay victoria
            }
        }
        return false; // Si termina el bucle y no encontro nada, no hay victoria
    }
}