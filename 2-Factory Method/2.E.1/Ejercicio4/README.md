# Ejercicio 4: Fábrica de exportadores de reportes financieros

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Un sistema contable exporta reportes en PDF o CSV, validando los datos antes de exportar y aplicando reglas propias de cada formato.

## Cómo se resolvió
- `ReporteFinanciero` guarda título, encabezados y filas.
- `ExportadorReporte` (interfaz) define `validar()` y `exportar()`. `ExportarPDF` exige título y un máximo de 6 columnas; `ExportadorCSV` exige que todas las filas tengan la misma cantidad de columnas.
- `GeneradorReporteFactory` es el creador: `crearExportador()` abstracto y `generarReporte()` (método plantilla `final`), que crea el exportador, valida y recién entonces exporta.
- `PDFReportFactory` y `CSVReportFactory` devuelven cada exportador.

## Archivos (`src/`)
`CSVReportFactory.java`, `ExportadorCSV.java`, `ExportadorReporte.java`, `ExportarPDF.java`, `GeneradorReporteFactory.java`, `Main.java`, `PDFReportFactory.java`, `ReporteFinanciero.java`


