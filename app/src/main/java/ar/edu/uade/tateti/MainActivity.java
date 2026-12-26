package ar.edu.uade.tateti;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Pantalla de inicio: nombre del jugador y elección de la ficha. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RadioButton circulo = findViewById(R.id.circulo);
        TextView campoNombre = findViewById(R.id.nombre);

        findViewById(R.id.boton).setOnClickListener(v -> {
            String nombre = campoNombre.getText().toString().trim();

            Intent partida = new Intent(this, GameActivity.class);
            partida.putExtra(GameActivity.NOMBRE, nombre.isEmpty() ? getString(R.string.invitado) : nombre);
            partida.putExtra(GameActivity.JUEGA_CON_CIRCULOS, circulo.isChecked());
            startActivity(partida);
        });
    }
}
