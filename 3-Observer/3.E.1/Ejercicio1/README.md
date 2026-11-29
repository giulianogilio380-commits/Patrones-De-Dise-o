# Ejercicio 1: Notificador de cambio de temperatura

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Una estación meteorológica debe actualizar varias pantallas cada vez que cambia la temperatura.

## Cómo se resolvió
- `Observador` (interfaz) define `actualizar(temperatura)`; `Pantalla` lo implementa.
- `Sujeto` guarda la lista de observadores y ofrece `suscribir`, `desuscribir` y `notificar`; `SensorTemperatura` hereda de él.
- `cambiarTemperatura()` guarda el valor y notifica a todas las pantallas suscritas.

## Archivos (`src/`)
`Main.java`, `Observador.java`, `Pantalla.java`, `SensorTemperatura.java`, `Sujeto.java`

