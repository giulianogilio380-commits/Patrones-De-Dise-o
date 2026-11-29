# Ejercicio 4: Administrador único de préstamos

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
Dos mostradores podían prestar el mismo ejemplar a socios distintos; se centraliza el estado de los préstamos.

## Cómo se resolvió
- `AdministradorPrestamos` es un Singleton con un mapa de préstamos activos por ejemplar (cada ejemplar tiene su identificador).
- `prestar()` rechaza un ejemplar ya prestado; `devolver()` rechaza un ejemplar sin préstamo, sin cambiar el estado; `porSocio()` lista los activos.
- Los dos `Mostrador` usan la misma instancia: lo prestado en uno se bloquea en el otro.

## Archivos (`src/`)
`AdministradorPrestamos.java`, `Main.java`, `Mostrador.java`, `Prestamo.java`


