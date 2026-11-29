public class CSVReportFactory extends GeneradorReporteFactory{
    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportadorCSV();
    }
}
