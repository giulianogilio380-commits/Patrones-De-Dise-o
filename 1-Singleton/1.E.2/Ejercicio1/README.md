# Ejercicio 1: Configuración general de una biblioteca

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Los módulos de préstamos y consultas necesitan los mismos datos (nombre, máximo de libros y plazo de devolución) y deben ver los cambios al instante.

## Cómo se resolvió
- `ConfiguracionBiblioteca` es un Singleton con atributos privados; rechaza nombres vacíos y números menores o iguales a cero.
- `ModuloPrestamos` y `ModuloConsultas` guardan la instancia que usan y la exponen con `getConfiguracion()`.
- El `Main` cambia valores y ambos módulos los reflejan, y compara con `==` que los dos módulos usan el mismo objeto.

## Archivos (`src/`)
`ConfiguracionBiblioteca.java`, `Main.java`, `ModuloConsultas.java`, `ModuloPrestamos.java`


