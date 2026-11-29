# Ejercicio 3: Marcador de puntuación para videojuego sencillo

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
La puntuación debe mostrarse en la pantalla del juego y en el registro de récords a la vez.

## Cómo se resolvió
- `Marcador` suma puntos con `sumarPuntos()` y notifica el total; no conoce a quienes lo escuchan.
- `ObservadorPuntuacion.actualizar(int)` lo implementan `PantallaJuego` y `RegistroRecord` (guarda el máximo).
- Los oyentes se pueden agregar o quitar mientras el juego corre.

## Archivos (`src/`)
`Main.java`, `Marcador.java`, `ObservadorPuntuacion.java`, `PantallaJuego.java`, `RegistroRecord.java`

