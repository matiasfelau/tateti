package ar.edu.uade.tateti;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Tablero y reglas del juego. No depende de Android, así que se puede probar sin emulador. */
public class ControlDeJuego {
    public static final int LADO = 3;
    private static final char VACIA = ' ';

    private final char[][] tablero = new char[LADO][LADO];
    private final Random aleatorio;

    public ControlDeJuego(Random aleatorio) {
        this.aleatorio = aleatorio;
        for (char[] fila : tablero) {
            Arrays.fill(fila, VACIA);
        }
    }

    /** Pone la ficha en la casilla. Devuelve false si ya estaba ocupada. */
    public boolean jugar(int fila, int columna, char ficha) {
        if (tablero[fila][columna] != VACIA) {
            return false;
        }
        tablero[fila][columna] = ficha;
        return true;
    }

    /** Elige una casilla libre al azar y juega ahí. Devuelve su fila y su columna. */
    public int[] jugarAlAzar(char ficha) {
        List<int[]> libres = casillasLibres();
        int[] casilla = libres.get(aleatorio.nextInt(libres.size()));
        jugar(casilla[0], casilla[1], ficha);
        return casilla;
    }

    public boolean gano(char ficha) {
        boolean diagonal = true;
        boolean diagonalInversa = true;

        for (int i = 0; i < LADO; i++) {
            boolean fila = true;
            boolean columna = true;
            for (int j = 0; j < LADO; j++) {
                fila &= tablero[i][j] == ficha;
                columna &= tablero[j][i] == ficha;
            }
            if (fila || columna) {
                return true;
            }
            diagonal &= tablero[i][i] == ficha;
            diagonalInversa &= tablero[i][LADO - 1 - i] == ficha;
        }

        return diagonal || diagonalInversa;
    }

    public boolean estaLleno() {
        return casillasLibres().isEmpty();
    }

    private List<int[]> casillasLibres() {
        List<int[]> libres = new ArrayList<>();
        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {
                if (tablero[fila][columna] == VACIA) {
                    libres.add(new int[]{fila, columna});
                }
            }
        }
        return libres;
    }
}
