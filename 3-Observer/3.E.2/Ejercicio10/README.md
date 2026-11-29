# Ejercicio 10: Sistema empresarial de cumplimiento normativo y auditoría de riesgos

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Un banco notifica a prevención de lavado, análisis legal y el organismo regulador cuando cambia el riesgo de una cuenta, y deja un registro de qué pasó.

## Cómo se resolvió
- `CuentaRiesgo` es el sujeto; `cambiarNivel()` (sincronizado) notifica de a uno.
- Cada observador va en su propio `try/catch`; el resultado queda en un `RegistroAuditoria` (record inmutable) y se devuelve una copia.
- `suscribir()` usa `addIfAbsent` (atómico) para evitar duplicados con varios hilos.
- `PrevencionLavado`, `AnalisisLegal` y `OrganismoRegulador` implementan `ObservadorRegulatorio`.

## Archivos (`src/`)
`AnalisisLegal.java`, `CuentaRiesgo.java`, `Main.java`, `ObservadorRegulatorio.java`, `OrganismoRegulador.java`, `PrevencionLavado.java`, `RegistroAuditoria.java`


