# Ejercicio 5: Gestor concurrente de reservas de una sala de lectura

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Una sala tiene 10 lugares y varios puestos reservan a la vez; no se pueden aceptar más reservas que lugares.

## Cómo se resolvió
- `GestorReservas` es un Singleton con *double-checked locking* y `volatile`, seguro ante hilos.
- `reservar()` verifica cupo y duplicado y registra la reserva en un solo método sincronizado (operación atómica). `cancelar()` solo libera si la reserva existía.
- El `Main` lanza 30 solicitudes desde 10 hilos: nunca hay más de 10 reservas.

## Archivos (`src/`)
`GestorReservas.java`, `Main.java`

