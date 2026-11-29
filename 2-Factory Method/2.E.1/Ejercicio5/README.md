# Ejercicio 5: Generador de personajes para videojuego de rol

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Un juego de rol permite elegir Guerrero, Mago o Arquero, cada uno con vida, ataque, defensa y arma inicial propios.

## Cómo se resolvió
- `Personajes` (abstracta) guarda vida, ataque, defensa y arma. `guerrero` (150/25/20, Espada), `mago` (80/40/8, Bastón mágico) y `arquero` (110/30/12, Arco) fijan sus valores en su propio constructor, así que no hay `if` gigantes.
- `personajeMuestra` es el creador con `crearPersonaje()` abstracto; `crearGuerrero`, `crearMago` y `crearArquero` devuelven cada clase.
- El cliente solo elige qué creador usar.

## Archivos (`src/`)
`Main.java`, `Personajes.java`, `arquero.java`, `crearArquero.java`, `crearGuerrero.java`, `crearMago.java`, `guerrero.java`, `mago.java`, `personajeMuestra.java`


