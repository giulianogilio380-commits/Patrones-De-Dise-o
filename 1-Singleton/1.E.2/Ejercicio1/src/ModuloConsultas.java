public class ModuloConsultas {
    private final ConfiguracionBiblioteca config = ConfiguracionBiblioteca.getInstancia();

    public ConfiguracionBiblioteca getConfiguracion() { return config; }

    public void mostrar() {
        System.out.println("Consultas: " + config.getNombre() + " | devolución " + config.getPlazoDevolucion() + " días");
    }
}
