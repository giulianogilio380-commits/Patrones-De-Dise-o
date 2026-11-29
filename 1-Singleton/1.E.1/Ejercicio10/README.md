# Ejercicio 10: Contenedor de estado global y auditoría de seguridad

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Las acciones críticas deben pasar por un auditor único que guarde una traza inalterable, ordenada y con sesión.

## Cómo se resolvió
- `AuditorSeguridad` es un `enum` Singleton (protegido contra reflexión y serialización).
- `registrar()` es sincronizado y garantiza marcas de tiempo estrictamente crecientes y un número de secuencia.
- `EventoAuditoria` es un `record` inmutable; `trazaCompleta()` devuelve una copia de la lista y `cantidad()` el total.

## Archivos (`src/`)
`AuditorSeguridad.java`, `EventoAuditoria.java`, `Main.java`

