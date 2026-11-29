public class ReportesRegulatorios implements ObservadorRiesgo {
    public String obtenerNombre() { return "Reportes regulatorios"; }
    public void procesar(String cliente, String nivel) {
        System.out.println("Reporte regulatorio generado para " + cliente);
    }
}
