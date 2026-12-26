package ar.edu.uade.tateti;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Random;

public class ControlDeJuegoTest {
    private final ControlDeJuego juego = new ControlDeJuego(new Random(7));

    @Test
    public void reconoceLasOchoLineas() {
        String[] lineas = {
                "XXX......", "...XXX...", "......XXX",
                "X..X..X..", ".X..X..X.", "..X..X..X",
                "X...X...X", "..X.X.X..",
        };

        for (String linea : lineas) {
            ControlDeJuego tablero = armar(linea);
            assertTrue(linea, tablero.gano('X'));
            assertFalse(linea, tablero.gano('O'));
        }
    }

    @Test
    public void unaLineaConFichasMezcladasNoGana() {
        assertFalse(armar("XXOOOXXXO").gano('X'));
        assertFalse(armar("XXOOOXXXO").gano('O'));
    }

    @Test
    public void elTableroVacioNoTieneGanador() {
        assertFalse(juego.gano('X'));
        assertFalse(juego.gano('O'));
        assertFalse(juego.estaLleno());
    }

    @Test
    public void noSePuedeJugarEnUnaCasillaOcupada() {
        assertTrue(juego.jugar(1, 1, 'X'));
        assertFalse(juego.jugar(1, 1, 'O'));
    }

    @Test
    public void laNovenaJugadaPuedeGanar() {
        ControlDeJuego tablero = armar("XOXOXOOX.");

        assertFalse(tablero.gano('X'));
        assertFalse(tablero.estaLleno());

        tablero.jugar(2, 2, 'X');

        assertTrue(tablero.gano('X'));
        assertTrue(tablero.estaLleno());
    }

    @Test
    public void laMaquinaSoloUsaCasillasLibres() {
        for (int jugadas = 1; jugadas <= 9; jugadas++) {
            assertFalse(juego.estaLleno());
            int[] casilla = juego.jugarAlAzar('O');
            assertFalse(juego.jugar(casilla[0], casilla[1], 'X'));
        }
        assertTrue(juego.estaLleno());
    }

    private static ControlDeJuego armar(String casillas) {
        ControlDeJuego tablero = new ControlDeJuego(new Random());
        for (int i = 0; i < casillas.length(); i++) {
            if (casillas.charAt(i) != '.') {
                tablero.jugar(i / 3, i % 3, casillas.charAt(i));
            }
        }
        return tablero;
    }
}
