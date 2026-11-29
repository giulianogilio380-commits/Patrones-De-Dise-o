# Ejercicio 7: Generador central de números de atención

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Tres terminales entregaban números repetidos porque cada una tenía su contador.

## Cómo se resolvió
- `GeneradorTurnos` es un Singleton que guarda el contador y el historial; `generar(terminal)` incrementa y registra desde qué terminal se pidió (sincronizado).
- `getUltimo()` consulta el último número sin incrementarlo; `getHistorial()` devuelve una copia.
- El `Main` pide 20 números alternando las 3 `Terminal` sin repetidos.

## Archivos (`src/`)
`GeneradorTurnos.java`, `Main.java`, `Terminal.java`


