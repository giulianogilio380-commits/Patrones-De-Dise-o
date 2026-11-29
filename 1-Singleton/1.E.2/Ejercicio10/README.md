# Ejercicio 10: Administrador concurrente de turnos de consultorio

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Recepción y autoservicio podían asignar el mismo horario a dos pacientes cuando consultaban a la vez.

## Cómo se resolvió
- `AdministradorTurnos` es un Singleton con *double-checked locking*; guarda los horarios cargados y los turnos reservados.
- `reservar()` verifica y asigna dentro del mismo método sincronizado, por lo que es atómico. `cancelar()` no cambia nada si el turno no existe.
- `Recepcion` y `PuestoAutoservicio` reservan, cancelan y consultan la agenda actualizada (`consultarAgenda()`: turnos asignados y horarios libres).
- El `Main` lanza 20 hilos sobre el mismo turno y solo uno lo logra.

## Archivos (`src/`)
`AdministradorTurnos.java`, `Main.java`, `PuestoAutoservicio.java`, `Recepcion.java`, `Turno.java`


