# Ejercicio 2: Indicador de estado de conexión de red

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Un icono y un mensaje de la barra de estado deben cambiar cuando la red pasa de activa a inactiva.

## Cómo se resolvió
- `MonitorRed` es el sujeto y acepta solo los estados Conectado, Desconectado e Intermitente.
- Solo notifica cuando el estado realmente cambia.
- `ObservadorRed.actualizar(estado)` lo implementan `IconoRed` y `TextoEstado`, que reaccionan sin consultar periódicamente.

## Archivos (`src/`)
`IconoRed.java`, `Main.java`, `MonitorRed.java`, `ObservadorRed.java`, `TextoEstado.java`

## Cómo ejecutarlo
Compilar todos los `.java` de `src/` y ejecutar la clase `Main`.
