public class Configuracion {
    private final String direccion;
    private final String credencial;
    private final boolean conexionSegura;

    public Configuracion(String direccion, String credencial, boolean conexionSegura) {
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La direccion es obligatoria.");
        }
        if (credencial == null || credencial.isBlank()) {
            throw new IllegalArgumentException("La credencial es obligatoria.");
        }
        this.direccion = direccion.trim();
        this.credencial = credencial.trim();
        this.conexionSegura = conexionSegura;
    }

    public String getDireccion() { return direccion; }
    public String getCredencial() { return credencial; }
    public boolean isConexionSegura() { return conexionSegura; }
}
