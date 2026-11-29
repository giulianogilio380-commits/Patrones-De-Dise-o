public class Main {
    public static void main(String[] args) {
        PerfilRiesgo perfil = new PerfilRiesgo("Cuenta corporativa 458", "Bajo");
        perfil.suscribir(new ControlLegal());
        perfil.suscribir(new PrevencionLavado());
        perfil.suscribir(new ReportesRegulatorios());
        perfil.cambiarNivel("Alto");
        System.out.println("\nAuditoría:");
        for (ResultadoAuditoria r : perfil.obtenerAuditoria()) {
            System.out.println(r.observador() + " | Éxito: " + r.exitoso() + " | " + r.detalle());
        }
    }
}
