# Ejercicio 4: Fábrica de generadores de facturas comerciales

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Un sistema de ventas emite comprobantes en dos formatos, Factura PDF y Ticket de caja, con validación previa de los datos.

## Cómo se resolvió
- `Venta` calcula subtotal, impuesto y total. `GeneradorComprobante` (interfaz) tiene `generar(venta)`.
- `GeneradorPdf` arma y guarda un PDF real de una página (`Factura.pdf`) usando solo Java estándar; `GeneradorTicket` imprime el ticket en consola.
- `CreadorComprobante` es el creador: `crearGenerador()` abstracto y `emitir()` (final), que primero valida la venta y luego crea el generador.
- `CreadorPdf` y `CreadorTicket` devuelven cada generador.

## Archivos (`src/`)
`CreadorComprobante.java`, `CreadorPdf.java`, `CreadorTicket.java`, `GeneradorComprobante.java`, `GeneradorPdf.java`, `GeneradorTicket.java`, `Main.java`, `Venta.java`


