# Ejercicio 2: Gestor de conexiones a base de datos simple

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Abrir y cerrar conexiones constantemente es costoso: se necesita un único canal de acceso a la base.

## Cómo se resolvió
- `BaseDeDatos` es un Singleton (constructor privado, `getInstance()`) que simula una única conexión (`activa()` / `desactivar()`).
- `consulta(sql)` y `actualizacion(sql)` funcionan solo con la conexión activa y siempre usan la misma instancia.
- Los métodos están sincronizados: el estado de la conexión es el mismo para todos los módulos.

## Archivos (`src/`)
`BaseDeDatos.java`, `Main.java`


