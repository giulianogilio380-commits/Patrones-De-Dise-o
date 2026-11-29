# Ejercicio 4: Sistema de alertas de stock bajo para comercio electrónico

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
La tienda debe avisar a Compras y a Marketing cuando el stock de un producto baja de un mínimo.

## Cómo se resolvió
- `Producto` encapsula nombre, stock y umbral; solo se modifica con `vender()`.
- Tras cada venta evalúa el umbral y notifica solo si el stock quedó por debajo (una vez, hasta que se recupere).
- `ObservadorStock.actualizar(producto, cantidad, umbral)`: `DepartamentoCompras` y `DepartamentoMarketing` deciden qué hacer con esos datos.

## Archivos (`src/`)
`DepartamentoCompras.java`, `DepartamentoMarketing.java`, `Main.java`, `ObservadorStock.java`, `Producto.java`

