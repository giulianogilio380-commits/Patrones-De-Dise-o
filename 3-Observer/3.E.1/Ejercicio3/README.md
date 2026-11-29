# Ejercicio 3: Registro automático de auditoría por consola

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Cada modificación de un empleado debe avisarse a un auditor de consola y a otro de archivo, sin acoplar la lógica de negocio.

## Cómo se resolvió
- `GestionEmpleados` es el sujeto: `modificarEmpleado()` arma el mensaje y notifica.
- `ObservadorAuditoria` (interfaz) la implementan `RegistroConsola` y `RegistroArchivo` (escribe en `auditoria.txt`).
- Los auditores se pueden agregar o quitar durante la ejecución; la lógica de negocio no conoce a ninguno.

## Archivos (`src/`)
`GestionEmpleados.java`, `Main.java`, `ObservadorAuditoria.java`, `RegistroArchivo.java`, `RegistroConsola.java`


