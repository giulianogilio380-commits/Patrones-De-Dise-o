# Ejercicio 10: Sistema empresarial de notificación de riesgos y cumplimiento legal

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Un banco debe avisar a los sistemas de cumplimiento legal, prevención de lavado y reportes regulatorios cada vez que cambia el riesgo de un cliente, dejando un registro de resultados.

## Cómo se resolvió
- `PerfilRiesgo` es el sujeto; `cambiarNivel()` (sincronizado) notifica a los observadores uno por uno.
- Cada observador va en su propio `try/catch`: un fallo no bloquea a los demás.
- Cada resultado (éxito o incidencia) queda en un `ResultadoAuditoria` (record inmutable); `obtenerAuditoria()` devuelve una copia.
- `suscribir()` usa `addIfAbsent`, que es atómico, para no registrar duplicados con varios hilos.

## Archivos (`src/`)
`ControlLegal.java`, `Main.java`, `ObservadorRiesgo.java`, `PerfilRiesgo.java`, `PrevencionLavado.java`, `ReportesRegulatorios.java`, `ResultadoAuditoria.java`


