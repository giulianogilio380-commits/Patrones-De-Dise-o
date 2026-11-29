# Ejercicio 9: Cola compartida de impresión administrativa

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Recepción, facturación y archivo envían documentos a la misma impresora desde varios hilos.

## Cómo se resolvió
- `GestorImpresion` es un Singleton que usa una `LinkedBlockingQueue` (orden de llegada) y un conjunto de identificadores únicos.
- `encolar()` está sincronizado y rechaza IDs repetidos o páginas inválidas; `procesarUno()` saca un documento y lo "imprime" por mensaje, así que cada uno se procesa una sola vez.
- El `Main` envía 30 documentos desde 10 hilos y luego muestra el informe de procesados.

## Archivos (`src/`)
`Documento.java`, `GestorImpresion.java`, `Main.java`


