import java.util.List;
public class ExportarPDF implements ExportadorReporte {
    @Override
    public boolean validar(ReporteFinanciero reporte) {
        // Regla específica de PDF: requiere título válido, datos y máximo 6 columnas para que quepa en página A4
        if (reporte == null || reporte.getTitulo() == null || reporte.getTitulo().isBlank()) {
            System.out.println("[Error PDF] El reporte debe tener un título.");
            return false;
        }
        if (reporte.getEncabezados() == null || reporte.getEncabezados().size() > 6) {
            System.out.println("[Error PDF] El formato PDF soporta un máximo de 6 columnas.");
            return false;
        }
        if (reporte.getFilas() == null || reporte.getFilas().isEmpty()) {
            System.out.println("[Error PDF] El reporte no contiene registros financieros.");
            return false;
        }
        return true;
    }

    @Override
    public void exportar(ReporteFinanciero reporte) {
        // Lógica de formateo PDF encapsulada
        System.out.println("=== GENERANDO ARCHIVO PDF ===");
        System.out.println("Documento: " + reporte.getTitulo().toUpperCase());
        System.out.println("--------------------------------------------------");
        System.out.println("| " + String.join(" | ", reporte.getEncabezados()) + " |");
        System.out.println("--------------------------------------------------");
        for (List<String> fila : reporte.getFilas()) {
            System.out.println("| " + String.join(" | ", fila) + " |");
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Archivo '" + reporte.getTitulo().replace(" ", "_") + ".pdf' generado con éxito.\n");
    }

}
