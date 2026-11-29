# Ejercicio 1: Notificador de clic en botón de interfaz

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Un botón debe avisar a la ventana principal (y a otros) cuando se hace clic, sin conocer sus detalles.

## Cómo se resolvió
- `Boton` es el sujeto: `suscribir`, `desuscribir` y `hacerClic()`.
- `ObservadorClic.alHacerClic()` lo implementan `VentanaPrincipal` y `ContadorClics`.
- Al desuscribir el contador, deja de recibir clics.

## Archivos (`src/`)
`Boton.java`, `ContadorClics.java`, `Main.java`, `ObservadorClic.java`, `VentanaPrincipal.java`

