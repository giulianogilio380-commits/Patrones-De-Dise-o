# Ejercicio 8: Registro compartido de movimientos de insumos

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Depósito, consultorios y laboratorio registran insumos por separado; se necesita un historial único y un saldo confiable.

## Cómo se resolvió
- `RegistroInsumos` es un Singleton con una lista de `Movimiento` (código, tipo, cantidad, sector, fecha).
- `registrar()` exige cantidades positivas y no deja que una SALIDA supere el saldo; el saldo inicial entra como una ENTRADA.
- Los movimientos no se pueden editar ni borrar desde afuera (se devuelven copias). Hay filtros por insumo y por sector, y `saldo()`.

## Archivos (`src/`)
`Main.java`, `Movimiento.java`, `RegistroInsumos.java`, `Sector.java`


