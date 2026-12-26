package ar.edu.uade.tateti;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

/** Pantalla de la partida: el jugador contra la máquina, que elige casillas al azar. */
public class GameActivity extends AppCompatActivity {
    static final String NOMBRE = "nombre";
    static final String JUEGA_CON_CIRCULOS = "juegaConCirculos";

    private static final int[][] CASILLAS = {
            {R.id.botonSuperiorIzquierda, R.id.botonSuperiorCentral, R.id.botonSuperiorDerecha},
            {R.id.botonCentroIzquierda, R.id.botonCentro, R.id.botonCentroDerecha},
            {R.id.botonInferiorIzquierda, R.id.botonInferiorCentral, R.id.botonInferiorDerecha},
    };

    private final ControlDeJuego juego = new ControlDeJuego(new Random());
    private final Button[][] botones = new Button[ControlDeJuego.LADO][ControlDeJuego.LADO];

    private TextView resultado;
    private String nombre;
    private char fichaJugador;
    private char fichaMaquina;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        boolean conCirculos = getIntent().getBooleanExtra(JUEGA_CON_CIRCULOS, false);
        fichaJugador = conCirculos ? 'O' : 'X';
        fichaMaquina = conCirculos ? 'X' : 'O';
        nombre = getIntent().getStringExtra(NOMBRE);

        TextView jugador = findViewById(R.id.Jugador);
        jugador.setText(getString(R.string.juega_con, nombre, String.valueOf(fichaJugador)));
        resultado = findViewById(R.id.Ganador);

        for (int i = 0; i < CASILLAS.length; i++) {
            for (int j = 0; j < CASILLAS[i].length; j++) {
                final int fila = i;
                final int columna = j;
                botones[i][j] = findViewById(CASILLAS[i][j]);
                botones[i][j].setOnClickListener(v -> jugarTurno(fila, columna));
            }
        }
    }

    private void jugarTurno(int fila, int columna) {
        if (!juego.jugar(fila, columna, fichaJugador)) {
            return;
        }
        marcar(fila, columna, fichaJugador);
        if (termino(fichaJugador, nombre)) {
            return;
        }

        int[] casilla = juego.jugarAlAzar(fichaMaquina);
        marcar(casilla[0], casilla[1], fichaMaquina);
        termino(fichaMaquina, getString(R.string.la_maquina));
    }

    private void marcar(int fila, int columna, char ficha) {
        botones[fila][columna].setText(String.valueOf(ficha));
    }

    /** Si la última jugada cerró la partida, muestra el resultado y bloquea el tablero. */
    private boolean termino(char ficha, String quien) {
        if (juego.gano(ficha)) {
            resultado.setText(getString(R.string.ganador, quien));
        } else if (juego.estaLleno()) {
            resultado.setText(R.string.empate);
        } else {
            return false;
        }

        for (Button[] fila : botones) {
            for (Button boton : fila) {
                boton.setClickable(false);
            }
        }
        return true;
    }
}
