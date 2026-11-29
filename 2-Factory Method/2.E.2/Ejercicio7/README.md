# Ejercicio 7: Generador de componentes de interfaz gráfica minimalista

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Un framework ligero dibuja Botones y Etiquetas adaptados al modo Escritorio o al modo Móvil.

## Cómo se resolvió
- `Boton` y `Etiqueta` son interfaces con `renderizar()` y su acción (`pulsar()` o `seleccionar()`).
- `BotonEscritorio`, `EtiquetaEscritorio`, `BotonMovil` y `EtiquetaMovil` son los productos, con tamaños propios de cada modo.
- `CreadorInterfaz` tiene dos métodos de fábrica (`crearBoton()` y `crearEtiqueta()`) y `mostrarInterfaz()`; `CreadorEscritorio` y `CreadorMovil` entregan siempre una familia coherente.

## Archivos (`src/`)
`Boton.java`, `BotonEscritorio.java`, `BotonMovil.java`, `CreadorEscritorio.java`, `CreadorInterfaz.java`, `CreadorMovil.java`, `Etiqueta.java`, `EtiquetaEscritorio.java`, `EtiquetaMovil.java`, `Main.java`

