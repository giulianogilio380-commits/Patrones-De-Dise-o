# Ejercicio 2: Registro centralizado de actividades de la biblioteca

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Préstamos, devoluciones y atención a socios registran sus actividades por separado; se necesita un historial único y ordenado.

## Cómo se resolvió
- `RegistroActividades` es un Singleton (no es una clase solo estática) con una lista privada de `Actividad` (fecha y hora, sector, descripción).
- `getHistorial()` devuelve una copia, por lo que no se puede modificar desde afuera; también hay `filtrarPorSector()` y `cantidad()`.
- Los tres `SectorBiblioteca` registran en el mismo objeto.

## Archivos (`src/`)
`Actividad.java`, `Main.java`, `RegistroActividades.java`, `SectorBiblioteca.java`


