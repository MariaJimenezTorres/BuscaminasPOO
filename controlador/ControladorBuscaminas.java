package controlador;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import java.io.IOException;
import java.util.InputMismatchException;
import modelo.Jugador;
import modelo.Tablero;
import persistencia.EstadoPartida;
import persistencia.GestorArchivos;
import vista.ConsolaVista;

/**
 * Controlador principal (patron MVC) que coordina la logica del juego, vista y archivos.
 */
public class ControladorBuscaminas {

    private Jugador jugador;
    private Tablero tablero;
    private final ConsolaVista vista;
    private final GestorArchivos gestorArchivos;

    public ControladorBuscaminas(Jugador jugador, Tablero tablero, ConsolaVista vista, GestorArchivos gestorArchivos) {
        this.jugador = jugador;
        this.tablero = tablero;
        this.vista = vista;
        this.gestorArchivos = gestorArchivos;
    }

    public void iniciarJuego() {
        vista.mostrarBienvenida(jugador);

        while (!tablero.isJuegoTerminado()) {
            vista.mostrarTablero(tablero);
            try {
                int opcion = vista.mostrarMenuYLeerOpcion();
                procesarOpcion(opcion);
            } catch (InputMismatchException e) {
                vista.mostrarMensaje("Error: debes ingresar un numero entero valido.");
                vista.pedirCoordenada(); // Consumir token invalido si quedo en buffer
            } catch (CoordenadaInvalidaException | CasillaYaDescubiertaException e) {
                vista.mostrarMensaje("Aviso: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                vista.mostrarMensaje("Error de indice fuera de rango en el tablero.");
            }
        }

        vista.mostrarResultadoFinal(jugador, tablero);
        guardarResumenSeguro();
        vista.cerrar();
    }

    private void procesarOpcion(int opcion) throws CoordenadaInvalidaException, CasillaYaDescubiertaException {
        switch (opcion) {
            case 1 -> {
                String coord = vista.pedirCoordenada();
                int[] fc = Tablero.parsearCoordenada(coord);
                tablero.descubrirCasilla(fc[0], fc[1]);
                jugador.incrementarMovimientos();
            }
            case 2 -> {
                String coord = vista.pedirCoordenada();
                int[] fc = Tablero.parsearCoordenada(coord);
                tablero.marcarCasilla(fc[0], fc[1]);
                vista.mostrarMensaje("Marca actualizada en " + coord.toUpperCase());
            }
            case 3 -> guardarPartida();
            case 4 -> cargarPartida();
            case 0 -> {
                vista.mostrarMensaje("Saliendo del juego...");
                guardarResumenSeguro();
                System.exit(0);
            }
            default -> vista.mostrarMensaje("Opcion no valida. Elige entre 0 y 4.");
        }
    }

    private void guardarPartida() {
        try {
            EstadoPartida estado = new EstadoPartida(jugador, tablero);
            gestorArchivos.guardarPartidaBinaria(estado);
            gestorArchivos.exportarResumenTexto(estado);
            vista.mostrarMensaje("Partida guardada correctamente.");
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar la partida: " + e.getMessage());
        }
    }

    private void cargarPartida() {
        try {
            EstadoPartida estado = gestorArchivos.cargarPartidaBinaria();
            this.jugador = estado.getJugador();
            this.tablero = estado.getTablero();
            vista.mostrarMensaje("Partida cargada para: " + jugador.getNombre());
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarMensaje("No se pudo cargar la partida: " + e.getMessage());
        }
    }

    private void guardarResumenSeguro() {
        try {
            gestorArchivos.exportarResumenTexto(new EstadoPartida(jugador, tablero));
        } catch (IOException ignored) {
            // No interrumpe el cierre del programa
        }
    }

    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        String nombre = vista.pedirNombreJugador();
        Jugador jugador = new Jugador(nombre);
        Tablero tablero = new Tablero();
        GestorArchivos gestor = new GestorArchivos();

        ControladorBuscaminas controlador = new ControladorBuscaminas(jugador, tablero, vista, gestor);
        controlador.iniciarJuego();
    }
}