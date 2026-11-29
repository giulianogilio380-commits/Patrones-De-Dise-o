# Ejercicio 10: Sistema empresarial de emisión de títulos de propiedad

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Un sistema notarial emite títulos electrónicos según la normativa de cada jurisdicción, con validación de identidad, código notarial y firma digital.

## Cómo se resolvió
- `SolicitudTitulo` es inmutable y rechaza datos vacíos, demasiado largos o con caracteres de control. `Titulo` (interfaz) tiene `TituloArgentina` y `TituloChile`.
- `CreadorTitulo` es el creador: `validarJurisdiccion()` y el método de fábrica `crearTitulo()` son abstractos, y `emitir()` (final) valida, arma el XML escapado, genera el código (UUID), firma con RSA y llama al método de fábrica.
- `CreadorTituloArgentina` (DNI de 7 u 8 dígitos) y `CreadorTituloChile` (RUT y matrícula CBR) validan y devuelven su título.
- Es seguro con varios hilos: el par de claves se crea una sola vez y de forma segura, y cada firma usa su propio objeto `Signature`.

## Archivos (`src/`)
`CreadorTitulo.java`, `CreadorTituloArgentina.java`, `CreadorTituloChile.java`, `Main.java`, `SolicitudTitulo.java`, `Titulo.java`, `TituloArgentina.java`, `TituloChile.java`


