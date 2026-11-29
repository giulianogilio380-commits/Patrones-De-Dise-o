# Ejercicio 4: Sistema de alertas de precio en lista de deseos

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Cuando baja el precio de un producto favorito se avisa por correo simulado y por aviso web.

## Cómo se resolvió
- `Producto` encapsula su precio y lo cambia solo con `actualizarPrecio()`.
- Notifica solo si el nuevo precio es menor al anterior, e incluye el porcentaje de rebaja.
- `ObservadorPrecio.precioReducido(...)` lo implementan `CorreoSimulado` y `AvisoWeb`.

## Archivos (`src/`)
`AvisoWeb.java`, `CorreoSimulado.java`, `Main.java`, `ObservadorPrecio.java`, `Producto.java`


