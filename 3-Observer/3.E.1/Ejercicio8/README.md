# Ejercicio 8: Refactorización de código acoplado hacia el patrón Observer

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Una app de proyectos llamaba directamente desde la tarea al módulo de correo y al de estadísticas.

## Cómo se resolvió
- `Tarea` solo gestiona su estado y notifica a una lista abstracta de `ObservadorTarea`; no conoce los módulos.
- `NotificadorCorreo` y `Estadisticas` implementan `ObservadorTarea`.
- Los módulos se registran desde el `Main` y se pueden cambiar sin tocar `Tarea`.

## Archivos (`src/`)
`Estadisticas.java`, `Main.java`, `NotificadorCorreo.java`, `ObservadorTarea.java`, `Tarea.java`


