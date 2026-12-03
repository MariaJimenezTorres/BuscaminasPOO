package persistencia;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import modelo.Tablero;

/**
 * Maneja la persistencia de la partida mediante serializacion binaria y reporte de texto.
 */
public class GestorArchivos {

    public static final String ARCHIVO_PARTIDA = "partida_buscaminas.dat";
    public static final String ARCHIVO_RESUMEN = "resumen_partida.txt";

    public void guardarPartidaBinaria(EstadoPartida estado) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_PARTIDA))) {
            oos.writeObject(estado);
        }
    }

    public EstadoPartida cargarPartidaBinaria() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_PARTIDA))) {
            return (EstadoPartida) ois.readObject();
        }
    }

    public void exportarResumenTexto(EstadoPartida estado) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_RESUMEN))) {
            bw.write("Jugador: " + estado.getJugador().getNombre());
            bw.newLine();
            bw.write("Movimientos: " + estado.getJugador().getMovimientos());
            bw.newLine();
            bw.write("Casillas seguras descubiertas: " + estado.getTablero().getCasillasSegurasDescubiertas());
            bw.newLine();
            bw.write("Estado terminado: " + estado.getTablero().isJuegoTerminado());
            bw.newLine();
            bw.write("Victoria: " + estado.getTablero().isVictoria());
            bw.newLine();
            for (int f = 0; f < Tablero.TAMANO; f++) {
                char filaLetra = (char) ('A' + f);
                StringBuilder sb = new StringBuilder(filaLetra + " ");
                for (int c = 0; c < Tablero.TAMANO; c++) {
                    sb.append(estado.getTablero().getCasilla(f, c).getSimboloVisible()).append(" ");
                }
                bw.write(sb.toString().trim());
                bw.newLine();
            }
        }
    }
}