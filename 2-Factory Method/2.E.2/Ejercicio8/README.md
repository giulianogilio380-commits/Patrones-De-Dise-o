# Ejercicio 8: Refactorización de código condicional hacia Factory Method

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Una aplicación vieja elegía con `if` el importador de datos (CSV, XML, JSON). Había que pasarlo a polimorfismo.

## Cómo se resolvió
- `Importador` (interfaz) define `importar(contenido)`. `ImportadorCsv` separa por líneas; `ImportadorJson` lee un arreglo de textos; `ImportadorXml` usa el parser DOM con protecciones contra XXE.
- `CreadorImportador` (abstracto), `CreadorCsv`, `CreadorXml` y `CreadorJson` son los creadores.
- `ServicioImportacion` recibe el creador y procesa los registros sin conocer el formato.

## Archivos (`src/`)
`CreadorCsv.java`, `CreadorImportador.java`, `CreadorJson.java`, `CreadorXml.java`, `Importador.java`, `ImportadorCsv.java`, `ImportadorJson.java`, `ImportadorXml.java`, `Main.java`, `ServicioImportacion.java`
