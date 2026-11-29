# Ejercicio 1: Configuración inicial de la aplicación

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Una aplicación debe leer sus parámetros desde un archivo una sola vez y compartirlos con todos sus módulos.

## Cómo se resolvió
- `Configuracion` carga `configuracion.properties` en su constructor privado, por lo que se lee una única vez, y expone `getInstance()`.
- `getValor(clave)` y `setValor(clave, valor)` (sincronizados) permiten consultar y cambiar parámetros desde cualquier lugar.
- El `Main` comprueba que dos referencias son la misma instancia.

## Archivos (`src/`)
`Configuracion.java`, `Main.java`


