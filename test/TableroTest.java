package test;

import static org.junit.jupiter.api.Assertions.*;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import java.util.Random;
import modelo.Tablero;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para verificar la logica principal de Tablero.
 */
class TableroTest {

    @Test
    void deberiaParsearCoordenadaValida() throws CoordenadaInvalidaException {
        int[] fc = Tablero.parsearCoordenada("A5");
        assertEquals(0, fc[0]);
        assertEquals(4, fc[1]);
    }

    @Test
    void deberiaLanzarExcepcionEnCoordenadaInvalida() {
        assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada("Z9"));
    }

    @Test
    void deberiaLanzarExcepcionAlDescubrirCasillaRepetida() throws Exception {
        Tablero tablero = new Tablero(new Random(42));
        tablero.descubrirCasilla(0, 0);
        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.descubrirCasilla(0, 0));
    }

    @Test
    void deberiaTerminarJuegoAlDescubrirMina() throws Exception {
        Tablero tablero = new Tablero(new Random(1));
        boolean encontroMina = false;
        for (int f = 0; f < Tablero.TAMANO && !encontroMina; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                if (tablero.getCasilla(f, c).esMina()) {
                    tablero.descubrirCasilla(f, c);
                    encontroMina = true;
                    break;
                }
            }
        }
        assertTrue(encontroMina);
        assertTrue(tablero.isJuegoTerminado());
        assertFalse(tablero.isVictoria());
    }
}