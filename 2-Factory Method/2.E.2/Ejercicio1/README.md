# Ejercicio 1: Generador básico de perfiles de usuario

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Una red social universitaria crea perfiles de Estudiante o Docente al registrarse, sin que la pantalla de registro dependa de las clases concretas.

## Cómo se resolvió
- `Perfil` (interfaz) define `getRol()` y `getPermisos()`; `Estudiante` y `Docente` devuelven sus datos.
- `CreadorPerfil` es el creador (`crearPerfil()` abstracto y `mostrarPerfil()`); `CreadorEstudiante` y `CreadorDocente` sobrescriben el método de fábrica.

## Archivos (`src/`)
`CreadorDocente.java`, `CreadorEstudiante.java`, `CreadorPerfil.java`, `Docente.java`, `Estudiante.java`, `Main.java`, `Perfil.java`

