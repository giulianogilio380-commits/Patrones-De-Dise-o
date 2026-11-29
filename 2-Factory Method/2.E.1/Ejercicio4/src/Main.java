import java.util.Arrays;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        // Datos financieros válidos
        List<String> encabezados = Arrays.asList("Cuenta", "Ingresos", "Egresos", "Saldo");
        List<List<String>> filas = Arrays.asList(
                Arrays.asList("Ventas Locales", "150000", "45000", "105000"),
                Arrays.asList("Servicios Cloud", "85000", "20000", "65000"),
                Arrays.asList("Consultoría", "40000", "5000", "35000")
        );

        ReporteFinanciero balanceMensual = new ReporteFinanciero("Balance Mensual Noviembre", encabezados, filas);

        // 1. Exportar a PDF
        GeneradorReporteFactory generadorPDF = new PDFReportFactory();
        generadorPDF.generarReporte(balanceMensual);

        // 2. Exportar a CSV
        GeneradorReporteFactory generadorCSV = new CSVReportFactory();
        generadorCSV.generarReporte(balanceMensual);

        // 3. Prueba de validación fallida (fila inconsistente para CSV)
        List<List<String>> filasCorruptas = Arrays.asList(
                Arrays.asList("Ventas Locales", "150000") // Faltan columnas
        );
        ReporteFinanciero reporteInvalido = new ReporteFinanciero("Reporte Incompleto", encabezados, filasCorruptas);
        generadorCSV.generarReporte(reporteInvalido);
    }
}