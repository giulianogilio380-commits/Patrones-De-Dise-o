# Ejercicio 9: Motor avanzado de eventos para arquitectura de microservicios simulada

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Servicios independientes publican y escuchan eventos como "UsuarioRegistrado" o "PagoAprobado" a través de un bus central.

## Cómo se resolvió
- `BusEventos` guarda un mapa tipo de evento → lista de observadores (`ConcurrentHashMap` con `CopyOnWriteArrayList`) para enrutar rápido.
- `publicar(Evento)` entrega el evento solo a los suscritos a ese tipo, de forma asíncrona (pool de hilos).
- Cada observador se ejecuta dentro de un `try/catch`: si uno falla, los demás igual reciben el evento. `cerrar()` apaga el pool.
- `Evento` es un record (tipo y datos); `ServicioUsuarios` y `ServicioPagos` son los observadores.

## Archivos (`src/`)
`BusEventos.java`, `Evento.java`, `Main.java`, `ObservadorEvento.java`, `ServicioPagos.java`, `ServicioUsuarios.java`


