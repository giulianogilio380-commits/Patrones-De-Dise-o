# Ejercicio 10: Sistema empresarial de emisión de comprobantes fiscales

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Un sistema multinacional emite facturas electrónicas según las leyes de cada país: validaciones, XML propio, código de autorización y firma digital.

## Cómo se resolvió
- `Comprobantes` es el producto abstracto e inmutable; `comprobanteArgentina` y `comprobanteChile` son los productos concretos.
- `comprobanteMuestra` es el creador. Su método de fábrica abstracto `crearComprobante(...)` devuelve el producto. `emitirComprobante()` (final) valida la jurisdicción, arma el XML, genera el código (UUID) y la firma RSA, y recién después llama al método de fábrica.
- `crearArgentina` (CUIT de 11 dígitos) y `crearChile` (RUT con guion) validan su jurisdicción y devuelven su producto.
- `DatosFiscales` rechaza datos obligatorios vacíos o un monto inválido, así que sin esos datos no se puede ni armar la solicitud.
- Es seguro con varios hilos: las claves son finales y cada firma usa su propio objeto `Signature`.

## Archivos (`src/`)
`Comprobantes.java`, `DatosFiscales.java`, `Main.java`, `comprobanteArgentina.java`, `comprobanteChile.java`, `comprobanteMuestra.java`, `crearArgentina.java`, `crearChile.java`

