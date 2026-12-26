# TaTeTi

Juego de tateti para Android contra la máquina. Se elige un nombre y una ficha, y la partida termina cuando alguien completa una línea o se llena el tablero.

> **In English:** a tic-tac-toe game for Android, written in Java with classic Views. You pick a name and a symbol and play against an opponent that chooses a random free square.

## Cómo está hecho

| Clase | Responsabilidad |
|---|---|
| `MainActivity` | Pantalla de inicio: nombre y elección de círculo o cruz |
| `GameActivity` | Pantalla de la partida: dibuja las jugadas y muestra el resultado |
| `ControlDeJuego` | Tablero y reglas. No depende de Android, así que se prueba sin emulador |

La máquina juega al azar en cualquier casilla libre: no intenta ganar ni bloquear.

## Cómo correrlo

Abrir la carpeta en Android Studio y ejecutar la configuración `app`. Funciona desde Android 6.0 (API 23).

Desde la consola, con JDK 17 y el SDK de Android:

```bash
./gradlew installDebug       # instala en el dispositivo o emulador conectado
./gradlew testDebugUnitTest  # pruebas de las reglas del juego
```

Trabajo grupal de 2024 para Ingeniería en Informática, UADE.
