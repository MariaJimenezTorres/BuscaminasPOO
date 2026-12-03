package modelo;

/**
 * Subclase de Casilla que representa una casilla con mina.
 */
public class CasillaMina extends Casilla {

    private static final long serialVersionUID = 1L;

    public CasillaMina(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    public String getSimboloDescubierto() {
        return "X";
    }
}