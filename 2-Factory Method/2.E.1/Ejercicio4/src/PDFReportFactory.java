public class PDFReportFactory extends GeneradorReporteFactory {
    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportarPDF();
    }
}
