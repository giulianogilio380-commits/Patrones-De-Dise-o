# Ejercicio 2: Creador de conexiones a motores de base de datos

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Un administrador de bases de datos debe conectarse a SQLite o PostgreSQL según lo que se configure, con un punto único de creación.

## Cómo se resolvió
- `BaseDeDatos` (abstracta) declara `abrirConexion()`, que ejecuta una consulta de prueba; `SQLite` y `PostegreSQL` la implementan.
- `mostrarConexiones` es el creador: tiene `crearConexion()` abstracto y `mostrarConexion()`, que usa la conexión creada.
- `conexionSQLite` y `conexionPostegreSQL` sobrescriben el método de fábrica y devuelven su conector.

## Archivos (`src/`)
`BaseDeDatos.java`, `Main.java`, `PostegreSQL.java`, `SQLite.java`, `conexionPostegreSQL.java`, `conexionSQLite.java`, `mostrarConexiones.java`


