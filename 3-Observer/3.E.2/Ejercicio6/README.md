# Ejercicio 6: Panel financiero de variación de divisas

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Se muestran en vivo las cotizaciones del dólar y del euro en varios paneles.

## Cómo se resolvió
- `MercadoDivisas` (uno por divisa) calcula la diferencia porcentual y envía un `CotizacionDivisa` (record).
- `ObservadorDivisa.actualizar(...)` lo implementan los `PanelDivisas` (gráfico y tabla), suscritos a las dos divisas.
- La lista es `CopyOnWriteArrayList`, segura si cambian los suscriptores durante el envío.

## Archivos (`src/`)
`CotizacionDivisa.java`, `Main.java`, `MercadoDivisas.java`, `ObservadorDivisa.java`, `PanelDivisas.java`

