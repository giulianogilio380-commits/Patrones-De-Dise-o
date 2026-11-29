# Ejercicio 6: Panel de cotizaciones bursátiles en tiempo real

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Una plataforma financiera debe enviar el precio de una acción y su variación a varios paneles de inversores.

## Cómo se resolvió
- `Mercado` actualiza el precio, calcula la variación porcentual y la envía en un `Cotizacion` (record con activo, precio y variación).
- `ObservadorCotizacion` lo implementa `PanelInversor`.
- La lista es un `CopyOnWriteArrayList`, así que se puede suscribir o desuscribir mientras se notifica.

## Archivos (`src/`)
`Cotizacion.java`, `Main.java`, `Mercado.java`, `ObservadorCotizacion.java`, `PanelInversor.java`

