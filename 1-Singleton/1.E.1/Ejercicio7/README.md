# Ejercicio 7: Cola de impresión centralizada

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Varias terminales envían documentos a una impresora compartida y deben procesarse en orden de llegada, sin perder ninguno.

## Cómo se resolvió
- `ImpresoraCentral` es un Singleton que guarda una cola (`ArrayDeque`) de `Documento` (nombre y autor).
- `encolar()` y `procesar()` están sincronizados: el procesamiento simula la impresión y va quitando los documentos de la cola.
- El `Main` encola desde 4 hilos para mostrar que no se pierde ningún trabajo.

## Archivos (`src/`)
`Documento.java`, `ImpresoraCentral.java`, `Main.java`


