# Ejercicio 3: Catálogo compartido de libros

**Patrón:** Singleton  |  **Serie:** 1.E.2

## De qué trata
El personal y la pantalla de consulta tenían listas separadas; ahora comparten un solo catálogo.

## Cómo se resolvió
- `Catalogo` es un Singleton con un mapa privado de `Libro` por código; no acepta códigos duplicados.
- `Libro` es inmutable y valida código, título, autor y cantidad (no negativa); al actualizar ejemplares se reemplaza el objeto.
- `agregar`, `buscar` (por título o autor) y `actualizarEjemplares`. `PantallaPersonal` agrega y `PantallaConsulta` ve el cambio al instante.

## Archivos (`src/`)
`Catalogo.java`, `Libro.java`, `Main.java`, `PantallaConsulta.java`, `PantallaPersonal.java`


