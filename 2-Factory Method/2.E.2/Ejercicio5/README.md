# Ejercicio 5: Generador de enemigos para videojuego de acción

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Un juego de disparos genera Soldados Rasos y Drones de Combate, cada uno con salud, daño, velocidad y táctica propios.

## Cómo se resolvió
- `Enemigo` (abstracta) guarda las estadísticas y la táctica inicial. `SoldadoRaso` (100/15/5) y `DroneCombate` (60/12/9) fijan sus valores en su constructor.
- `CreadorEnemigo` (abstracto), `CreadorSoldado` y `CreadorDrone` son los creadores.
- `RegistroEnemigos` permite pedir un enemigo solo indicando su tipo en texto ("soldado", "drone"), sin condicionales en el cliente.

## Archivos (`src/`)
`CreadorDrone.java`, `CreadorEnemigo.java`, `CreadorSoldado.java`, `DroneCombate.java`, `Enemigo.java`, `Main.java`, `RegistroEnemigos.java`, `SoldadoRaso.java`


