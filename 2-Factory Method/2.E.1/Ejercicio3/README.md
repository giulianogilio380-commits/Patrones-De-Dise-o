# Ejercicio 3: Sistema de notificaciones multiplataforma básico

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Una plataforma envía alertas por correo o SMS usando una interfaz unificada de envío.

## Cómo se resolvió
- `Notificacion` (interfaz) define `enviar(mensaje)`; `Email` y `SMS` la implementan (envío simulado por consola).
- `Aviso` es el creador: `crearNotificacion()` abstracto y `procesarEnvio(mensaje)`, que crea el notificador y envía.
- `AvisoEmail` y `AvisoSMS` producen cada canal. Quien consume solo conoce `Notificacion`.

## Archivos (`src/`)
`Aviso.java`, `AvisoEmail.java`, `AvisoSMS.java`, `Email.java`, `Main.java`, `Notificacion.java`, `SMS.java`


