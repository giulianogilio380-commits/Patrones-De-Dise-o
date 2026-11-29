# Ejercicio 8: Refactorización de código acoplado hacia bus de eventos

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Una app de inventarios llamaba directo desde el producto a facturación y estadísticas.

## Cómo se resolvió
- `Inventario` solo gestiona su stock (no permite negativos) y notifica a una lista abstracta.
- `ObservadorInventario.cambioStock(producto, stock)` lo implementan `ModuloFacturacion` y `ModuloEstadisticas`.
- El inventario no conoce a los módulos.

## Archivos (`src/`)
`Inventario.java`, `Main.java`, `ModuloEstadisticas.java`, `ModuloFacturacion.java`, `ObservadorInventario.java`


