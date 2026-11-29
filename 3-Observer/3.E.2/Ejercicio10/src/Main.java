public class Main {
    public static void main(String[] args) {
        CuentaRiesgo cuenta = new CuentaRiesgo("Cuenta 9001", "Bajo");
        cuenta.suscribir(new PrevencionLavado());
        cuenta.suscribir(new AnalisisLegal());
        cuenta.suscribir(new OrganismoRegulador());
        cuenta.cambiarNivel("Alto");
        System.out.println("\nRegistros inmutables de auditoría:");
        for (RegistroAuditoria r : cuenta.obtenerRegistros()) {
            System.out.println(r.observador() + " | Exitoso: " + r.exitoso() + " | " + r.detalle());
        }
    }
}
