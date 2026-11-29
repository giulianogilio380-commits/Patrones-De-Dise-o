public interface ExportadorReporte {
    boolean validar(ReporteFinanciero reporte);
    void exportar(ReporteFinanciero reporte);
}
