# Ejercicio 3: Registro de eventos (Logger) básico

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Toda la aplicación debe registrar eventos en un único lugar, con su nivel y una marca de tiempo.

## Cómo se resolvió
- `Logger` es un Singleton con `info()`, `warning()` y `error()`.
- Cada mensaje se imprime con la fecha y hora automática y su nivel (INFO, WARNING, ERROR).
- El método interno de escritura está sincronizado para evitar que se mezclen mensajes con varios hilos.

## Archivos (`src/`)
`Logger.java`, `Main.java`


