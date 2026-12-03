package modelo;

/**
 * Interfaz que define la capacidad de marcar o desmarcar una casilla sospechosa.
 */
public interface Marcable {
    void alternarMarca();
    boolean isMarcada();
}