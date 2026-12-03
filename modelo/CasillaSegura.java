package modelo;

/**
 * Subclase de Casilla que representa una casilla segura (vacia o con numero).
 */
public class CasillaSegura extends Casilla {

    private static final long serialVersionUID = 1L;

    public CasillaSegura(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean esMina() {
        return false;
    }

    @Override
    public String getSimboloDescubierto() {
        if (getMinasAdyacentes() == 0) {
            return "V";
        }
        return String.valueOf(getMinasAdyacentes());
    }
}