# Ejercicio 7: Generador de elementos de interfaz gráfica adaptativa

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Un framework visual debe dibujar Botones y Campos de texto con estilo Oscuro de escritorio o Minimalista móvil, sin mezclar estilos.

## Cómo se resolvió
- `Componente` (abstracta) define `renderizar()` e `interactuar()`. Hay cuatro productos: `botonOscuro`, `campoOscuro`, `botonMinimalista` y `campoMinimalista`.
- `interfazMuestra` es el creador con dos métodos de fábrica (`crearBoton()` y `crearCampoTexto()`) y `mostrarInterfaz()`.
- `crearOscura` y `crearMinimalista` devuelven siempre componentes del mismo estilo, por lo que no se mezclan.

## Archivos (`src/`)
`Componente.java`, `Main.java`, `botonMinimalista.java`, `botonOscuro.java`, `campoMinimalista.java`, `campoOscuro.java`, `crearMinimalista.java`, `crearOscura.java`, `interfazMuestra.java`

