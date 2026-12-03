package modelo;

import java.io.Serializable;

/**
 * Clase base abstracta que representa una casilla del tablero de Buscaminas.
 * Aplica encapsulamiento y sirve como base para herencia y polimorfismo.
 */
public abstract class Casilla implements Marcable, Serializable {

    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private boolean descubierta;
    private boolean marcada;
    private int minasAdyacentes;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.descubierta = false;
        this.marcada = false;
        this.minasAdyacentes = 0;
    }

    /**
     * Indica si la casilla contiene una mina (polimorfismo entre subclases).
     */
    public abstract boolean esMina();

    /**
     * Devuelve el caracter que representa esta casilla cuando esta descubierta.
     * X = mina, V = espacio vacio seleccionado, o numero de minas cercanas.
     */
    public abstract String getSimboloDescubierto();

    public String getSimboloVisible() {
        if (descubierta) {
            return getSimboloDescubierto();
        }
        if (marcada) {
            return "P"; // P = bandera/marcada por el jugador
        }
        return "#"; // # = casilla cubierta
    }

    @Override
    public void alternarMarca() {
        if (!descubierta) {
            this.marcada = !this.marcada;
        }
    }

    @Override
    public boolean isMarcada() {
        return marcada;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }
}