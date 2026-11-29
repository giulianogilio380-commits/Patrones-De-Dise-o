# Ejercicio 2: Creador de conexiones a repositorios de archivos

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Una aplicación guarda archivos en el disco local o en la nube, según la preferencia del usuario.

## Cómo se resolvió
- `Almacenamiento` (interfaz) define `guardar()` y `recuperar()`. `AlmacenamientoLocal` escribe en una carpeta y bloquea rutas que salgan de ella; `AlmacenamientoNube` simula la nube con un mapa concurrente.
- `CreadorAlmacenamiento` es el creador abstracto; `CreadorLocal` y `CreadorNube` devuelven su almacenamiento ya configurado.
- `GestorArchivos` (la lógica de negocio) recibe el creador y solo usa la interfaz.

## Archivos (`src/`)
`Almacenamiento.java`, `AlmacenamientoLocal.java`, `AlmacenamientoNube.java`, `CreadorAlmacenamiento.java`, `CreadorLocal.java`, `CreadorNube.java`, `GestorArchivos.java`, `Main.java`

