# Ejercicio 9: Sistema de monitoreo de métricas de rendimiento

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Una plataforma necesita un colector único de contadores y latencias, usado por muchos hilos y con límite de memoria.

## Cómo se resolvió
- `ColectorMetricas` es un Singleton que usa `ConcurrentHashMap` y `LongAdder`, así los hilos no se bloquean entre sí.
- `incrementar()` y `registrarLatencia()` suman métricas; `exportar()` devuelve un resumen.
- Al llegar a 1000 operaciones, las métricas se limpian (control de capacidad) y solo ahí se usa un bloqueo.

## Archivos (`src/`)
`ColectorMetricas.java`, `Main.java`


