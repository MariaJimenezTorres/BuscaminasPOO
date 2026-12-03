package persistencia;

import java.io.Serializable;
import modelo.Jugador;
import modelo.Tablero;

/**
 * Contenedor serializable con el estado completo de la partida.
 */
public class EstadoPartida implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Jugador jugador;
    private final Tablero tablero;

    public EstadoPartida(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }
}