# Ejercicio 6: Factoría de métodos de envío logístico

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Una tienda calcula el costo y el plazo de envío con Correo Postal, Envío Expreso o Retiro en Sucursal.

## Cómo se resolvió
- `PedidoEnvio` (peso, distancia, provincia, código postal, sucursal) y `TipoEnvio` (enum).
- `ServicioEnvio` (interfaz) calcula y devuelve un `ResultadoEnvio` con costo y tiempo estimado. `ServicioCorreoPostal`, `ServicioExpreso` y `ServicioRetiro` tienen su propia tarifa.
- `CreadorEnvio` es el creador: `crearServicio()` y `validarDestino()` abstractos, y `procesar()` (final), que valida el pedido, valida el destino y calcula.
- `CreadorCorreoPostal` (hasta 30 kg), `CreadorExpreso` (hasta 20 kg y 1000 km) y `CreadorRetiro` (exige sucursal) validan su propio destino. `RegistroEnvios` elige el creador según el tipo del pedido.

## Archivos (`src/`)
`CreadorCorreoPostal.java`, `CreadorEnvio.java`, `CreadorExpreso.java`, `CreadorRetiro.java`, `Main.java`, `PedidoEnvio.java`, `RegistroEnvios.java`, `ResultadoEnvio.java`, `ServicioCorreoPostal.java`, `ServicioEnvio.java`, `ServicioExpreso.java`, `ServicioRetiro.java`, `TipoEnvio.java`

