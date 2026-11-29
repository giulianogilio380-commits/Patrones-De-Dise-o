# Ejercicio 6: Configuración general de un hospital

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Recepción y consultorios deben consultar el mismo nombre, horario y duración de turnos.

## Cómo se resolvió
- `ConfiguracionHospital` es un Singleton de inicialización diferida (se crea al primer uso) con *double-checked locking*.
- Valida el nombre, que la duración sea positiva y que el cierre sea posterior a la apertura.
- `Recepcion` y `Consultorio` consultan la misma instancia y ven los cambios al instante.

## Archivos (`src/`)
`ConfiguracionHospital.java`, `Consultorio.java`, `Main.java`, `Recepcion.java`


