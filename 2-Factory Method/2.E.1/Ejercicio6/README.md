# Ejercicio 6: Factoría de métodos de pago para comercio electrónico

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Una tienda procesa pagos con tarjeta, transferencia o monedero digital; cada uno tiene su recargo y su monto mínimo.

## Cómo se resolvió
- `Pagos` (abstracta) define `cobrar(monto)` y devuelve un `ComprobantePago`. Tarjeta suma 5 %, monedero descuenta 2 % y transferencia no modifica el monto.
- `pagoMuestra` es el creador: `crearPago(monto)` abstracto y `procesarPago(monto)`, que valida el monto, crea el medio de pago, cobra y muestra el comprobante.
- `crearTarjeta` (mínimo $1000), `crearTransferencia` ($500) y `crearMonedero` ($100) validan el mínimo antes de crear el pago.

## Archivos (`src/`)
`ComprobantePago.java`, `Main.java`, `Pagos.java`, `crearMonedero.java`, `crearTarjeta.java`, `crearTransferencia.java`, `pagoMonedero.java`, `pagoMuestra.java`, `pagoTarjeta.java`, `pagoTransferencia.java`


