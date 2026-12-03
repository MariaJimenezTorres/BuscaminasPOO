package excepciones;

/**
 * Excepcion lanzada cuando la coordenada ingresada no existe en el tablero.
 */
public class CoordenadaInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaException(String mensaje) {
        super(mensaje);
    }
}