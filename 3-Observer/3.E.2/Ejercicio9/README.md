# Ejercicio 9: Motor asíncrono de eventos para monitoreo de servidores

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Microservicios reaccionan a alertas como "CPU al 90 %" o "Fallo de disco" mediante un bus central.

## Cómo se resolvió
- `BusAlertas` guarda un mapa tipo de alerta → lista de observadores y envía cada alerta solo a los suscritos a ese tipo.
- Usa un pool de 3 hilos (asíncrono) y un `try/catch` por observador, así un fallo no corta a los demás.
- `AlertaServidor` (record) lleva tipo, severidad y descripción; `ServicioContingencia` es el observador.

## Archivos (`src/`)
`AlertaServidor.java`, `BusAlertas.java`, `Main.java`, `ObservadorAlerta.java`, `ServicioContingencia.java`


