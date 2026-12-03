package vista;

import java.util.InputMismatchException;
import java.util.Scanner;
import modelo.Jugador;
import modelo.Tablero;

/**
 * Vista de consola encargada de mostrar el tablero, menus y leer entradas del usuario.
 */
public class ConsolaVista {

    private final Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public String pedirNombreJugador() {
        System.out.print("Ingresa tu nombre: ");
        return scanner.nextLine();
    }

    public void mostrarBienvenida(Jugador jugador) {
        System.out.println("\n=== BUSCAMINAS POO (10x10) ===");
        System.out.println("Jugador: " + jugador.getNombre() + " | Minas: " + Tablero.TOTAL_MINAS);
        System.out.println("Simbolos: # cubierto | P marcado | V vacio descubierto | X mina | 1-8 minas cerca");
    }

    public void mostrarTablero(Tablero tablero) {
        System.out.println();
        System.out.print("   ");
        for (int c = 1; c <= Tablero.TAMANO; c++) {
            System.out.printf("%2d ", c);
        }
        System.out.println();

        for (int f = 0; f < Tablero.TAMANO; f++) {
            char letraFila = (char) ('A' + f);
            System.out.printf("%c  ", letraFila);
            for (int c = 0; c < Tablero.TAMANO; c++) {
                System.out.printf("%2s ", tablero.getCasilla(f, c).getSimboloVisible());
            }
            System.out.println();
        }
        System.out.println();
    }

    public int mostrarMenuYLeerOpcion() throws InputMismatchException {
        System.out.println("Elige una opcion:");
        System.out.println("1. Descubrir casilla (ej. A5)");
        System.out.println("2. Marcar / desmarcar casilla como mina (ej. B3)");
        System.out.println("3. Guardar partida");
        System.out.println("4. Cargar partida guardada");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar salto de linea
        return opcion;
    }

    public String pedirCoordenada() {
        System.out.print("Ingresa coordenada (ejemplo A5): ");
        return scanner.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarResultadoFinal(Jugador jugador, Tablero tablero) {
        mostrarTablero(tablero);
        if (tablero.isVictoria()) {
            System.out.println("FELICITACIONES, " + jugador.getNombre() + "! Descubriste todas las casillas seguras.");
        } else {
            System.out.println("BOOM! Pisaste una mina (X). Fin del juego para " + jugador.getNombre() + ".");
        }
        System.out.println("Movimientos realizados: " + jugador.getMovimientos());
    }

    public void cerrar() {
        scanner.close();
    }
}