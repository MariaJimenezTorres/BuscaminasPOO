package modelo;

import java.io.Serializable;

/**
 * Representa al jugador en una partida de Buscaminas.
 */
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private int movimientos;

    public Jugador(String nombre) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Jugador" : nombre.trim();
        this.movimientos = 0;
    }

    public void incrementarMovimientos() {
        this.movimientos++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre.trim();
        }
    }

    public int getMovimientos() {
        return movimientos;
    }
}