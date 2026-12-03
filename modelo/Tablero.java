package modelo;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import java.io.Serializable;
import java.util.Random;

/**
 * Gestiona la matriz de 10x10 casillas, minas, expansion automatica y estado del juego.
 */
public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int TAMANO = 10;
    public static final int TOTAL_MINAS = 10;

    private final Casilla[][] matriz;
    private boolean juegoTerminado;
    private boolean victoria;
    private int casillasSegurasDescubiertas;

    public Tablero() {
        this.matriz = new Casilla[TAMANO][TAMANO];
        inicializarTablero(new Random());
    }

    // Constructor auxiliar para pruebas deterministas (TDD)
    public Tablero(Random random) {
        this.matriz = new Casilla[TAMANO][TAMANO];
        inicializarTablero(random);
    }

    private void inicializarTablero(Random random) {
        this.juegoTerminado = false;
        this.victoria = false;
        this.casillasSegurasDescubiertas = 0;

        boolean[][] esMina = new boolean[TAMANO][TAMANO];
        int minasColocadas = 0;

        while (minasColocadas < TOTAL_MINAS) {
            int f = random.nextInt(TAMANO);
            int c = random.nextInt(TAMANO);
            if (!esMina[f][c]) {
                esMina[f][c] = true;
                minasColocadas++;
            }
        }

        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                if (esMina[f][c]) {
                    matriz[f][c] = new CasillaMina(f, c);
                } else {
                    matriz[f][c] = new CasillaSegura(f, c);
                }
            }
        }

        calcularMinasAdyacentes();
    }

    private void calcularMinasAdyacentes() {
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                if (!matriz[f][c].esMina()) {
                    matriz[f][c].setMinasAdyacentes(contarMinasAlrededor(f, c));
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int col) {
        int contador = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc) && matriz[nf][nc].esMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    public boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < TAMANO && col >= 0 && col < TAMANO;
    }

    /**
     * Convierte coordenadas tipo "A5" o "J10" en [fila, columna].
     */
    public static int[] parsearCoordenada(String entrada) throws CoordenadaInvalidaException {
        if (entrada == null) {
            throw new CoordenadaInvalidaException("La coordenada no puede estar vacia.");
        }
        String limpia = entrada.trim().toUpperCase();
        if (limpia.length() < 2 || limpia.length() > 3) {
            throw new CoordenadaInvalidaException("Formato invalido. Usa por ejemplo A5 o J10.");
        }

        char letraFila = limpia.charAt(0);
        int fila = letraFila - 'A';
        if (fila < 0 || fila >= TAMANO) {
            throw new CoordenadaInvalidaException("Fila invalida. Debe estar entre A y J.");
        }

        int columna;
        try {
            columna = Integer.parseInt(limpia.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new CoordenadaInvalidaException("Columna invalida. Debe ser un numero del 1 al 10.");
        }

        if (columna < 0 || columna >= TAMANO) {
            throw new CoordenadaInvalidaException("Columna fuera de rango. Debe estar entre 1 y 10.");
        }

        return new int[]{fila, columna};
    }

    /**
     * Descubre una casilla. Si es vacia (0 minas alrededor), expande adyacentes.
     */
    public void descubrirCasilla(int fila, int col)
            throws CoordenadaInvalidaException, CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new CoordenadaInvalidaException("Coordenada fuera del tablero 10x10.");
        }

        Casilla casilla = matriz[fila][col];
        if (casilla.isDescubierta()) {
            throw new CasillaYaDescubiertaException("Esa casilla ya fue descubierta.");
        }
        if (casilla.isMarcada()) {
            throw new CasillaYaDescubiertaException("La casilla esta marcada. Desmarcala antes de descubrirla.");
        }

        if (casilla.esMina()) {
            casilla.setDescubierta(true);
            revelarTodasLasMinas();
            this.juegoTerminado = true;
            this.victoria = false;
            return;
        }

        expandirSegura(fila, col);
        verificarVictoria();
    }

    private void expandirSegura(int fila, int col) {
        if (!esCoordenadaValida(fila, col)) {
            return;
        }
        Casilla actual = matriz[fila][col];
        if (actual.isDescubierta() || actual.esMina()) {
            return;
        }

        actual.setDescubierta(true);
        casillasSegurasDescubiertas++;

        // Solo expande en cadena si la casilla no tiene minas adyacentes
        if (actual.getMinasAdyacentes() == 0) {
            for (int df = -1; df <= 1; df++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (df != 0 || dc != 0) {
                        expandirSegura(fila + df, col + dc);
                    }
                }
            }
        }
    }

    private void revelarTodasLasMinas() {
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                if (matriz[f][c].esMina()) {
                    matriz[f][c].setDescubierta(true);
                }
            }
        }
    }

    private void verificarVictoria() {
        int totalSeguras = (TAMANO * TAMANO) - TOTAL_MINAS;
        if (casillasSegurasDescubiertas >= totalSeguras) {
            this.juegoTerminado = true;
            this.victoria = true;
        }
    }

    public void marcarCasilla(int fila, int col) throws CoordenadaInvalidaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new CoordenadaInvalidaException("Coordenada fuera del tablero 10x10.");
        }
        matriz[fila][col].alternarMarca();
    }

    public Casilla getCasilla(int fila, int col) {
        return matriz[fila][col];
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public int getCasillasSegurasDescubiertas() {
        return casillasSegurasDescubiertas;
    }
}