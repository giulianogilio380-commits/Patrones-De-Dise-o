# Ejercicio 5: Administrador de dispositivos de hardware únicos

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Un robot industrial se conecta a un único puerto serial; dos módulos enviando comandos a la vez podrían dañarlo.

## Cómo se resolvió
- `ControladorHardware` es un `enum` con un solo valor (`INSTANCIA`), la forma más segura de Singleton ante duplicación.
- `enviarComando()`, `leerEstado()` y `estaDisponible()` están sincronizados, así que un solo comando entra a la vez.
- `ModuloRobot` consulta la disponibilidad y envía el comando usando la misma instancia.

## Archivos (`src/`)
`ControladorHardware.java`, `Main.java`, `ModuloRobot.java`


