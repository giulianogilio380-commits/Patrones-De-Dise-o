# Ejercicio 8: Refactorización de código acoplado hacia Factory Method

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Una aplicación vieja elegía con `if` anidados el compresor (ZIP, TAR, GZ). Había que reemplazar eso por polimorfismo.

## Cómo se resolvió
- `Compresores` (abstracta) define `comprimir(nombre)`; `compresorZip`, `compresorTar` y `compresorGz` la implementan.
- `compresorMuestra` es el creador (`crearCompresor()` abstracto); `crearZip`, `crearTar` y `crearGz` lo sobrescriben.
- `ServicioArchivos` recibe el creador por constructor y solo lo usa; no conoce clases concretas ni tiene condicionales. La selección y la compresión quedan separadas.

## Archivos (`src/`)
`Compresores.java`, `Main.java`, `ServicioArchivos.java`, `compresorGz.java`, `compresorMuestra.java`, `compresorTar.java`, `compresorZip.java`, `crearGz.java`, `crearTar.java`, `crearZip.java`
