public abstract class GeneradorReporteFactory {
    protected abstract ExportadorReporte crearExportador();

    // Método plantilla (Template Method) que combina creación, validación y exportación
    public final void generarReporte(ReporteFinanciero reporte) {
        ExportadorReporte exportador = crearExportador();

        if (exportador.validar(reporte)) {
            exportador.exportar(reporte);
        } else {
            System.out.println("Exportación abortada debido a errores de validación en los datos.\n");
        }
    }
}
