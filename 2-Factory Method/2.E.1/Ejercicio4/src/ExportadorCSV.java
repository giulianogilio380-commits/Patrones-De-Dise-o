import java.util.List;
    public class ExportadorCSV implements ExportadorReporte {

        private static final String SEPARADOR = ";";

        @Override
        public boolean validar(ReporteFinanciero reporte) {
            // Regla específica de CSV: consistencia estricta en la cantidad de columnas por fila
            if (reporte == null || reporte.getEncabezados() == null || reporte.getEncabezados().isEmpty()) {
                System.out.println("[Error CSV] Faltan los encabezados de columna.");
                return false;
            }
            if (reporte.getFilas() == null || reporte.getFilas().isEmpty()) {
                System.out.println("[Error CSV] No hay filas para exportar.");
                return false;
            }

            int columnasEsperadas = reporte.getEncabezados().size();
            for (int i = 0; i < reporte.getFilas().size(); i++) {
                if (reporte.getFilas().get(i).size() != columnasEsperadas) {
                    System.out.println("[Error CSV] La fila " + (i + 1) + " no coincide con el número de encabezados.");
                    return false;
                }
            }
            return true;
        }

        @Override
        public void exportar(ReporteFinanciero reporte) {
            // Lógica de formateo CSV encapsulada
            System.out.println("=== GENERANDO ARCHIVO CSV ===");
            System.out.println(String.join(SEPARADOR, reporte.getEncabezados()));
            for (List<String> fila : reporte.getFilas()) {
                System.out.println(String.join(SEPARADOR, fila));
            }
            System.out.println("Archivo '" + reporte.getTitulo().replace(" ", "_") + ".csv' generado con éxito.\n");
        }
    }
