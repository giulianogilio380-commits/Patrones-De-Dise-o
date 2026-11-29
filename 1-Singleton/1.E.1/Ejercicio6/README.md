# Ejercicio 6: Gestor de temas y apariencia visual

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Una aplicación alterna entre tema claro y oscuro, y todas las vistas deben cambiar a la vez.

## Cómo se resolvió
- `GestorTemas` es un Singleton que guarda el tema actual (enum `Tema`) y sus colores de fondo y texto.
- Los colores solo cambian mediante `cambiarTema()`, que es el único método que los modifica.
- Las `Vista`s consultan al gestor, por lo que todas muestran el mismo tema.

## Archivos (`src/`)
`GestorTemas.java`, `Main.java`, `Vista.java`


