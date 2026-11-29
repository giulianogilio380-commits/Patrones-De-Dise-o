# Ejercicio 3: Sistema de alertas por canal de texto

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Un software de monitoreo envía alertas a los administradores por consola o archivo de registro.

## Cómo se resolvió
- `Alerta` (interfaz) define `enviar(mensaje)`; `AlertaConsola` imprime y `AlertaArchivo` agrega la línea al archivo.
- `CreadorAlerta` (abstracto), `CreadorConsola` y `CreadorArchivo` crean cada canal.
- `MonitorServidor` recibe el creador y solo conoce `Alerta`.

## Archivos (`src/`)
`Alerta.java`, `AlertaArchivo.java`, `AlertaConsola.java`, `CreadorAlerta.java`, `CreadorArchivo.java`, `CreadorConsola.java`, `Main.java`, `MonitorServidor.java`

