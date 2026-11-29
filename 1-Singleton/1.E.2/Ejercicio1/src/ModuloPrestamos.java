public class ModuloPrestamos {
    private final ConfiguracionBiblioteca config = ConfiguracionBiblioteca.getInstancia();

    public ConfiguracionBiblioteca getConfiguracion() { return config; }

    public void mostrar() {
        System.out.println("Préstamos: " + config.getNombre() + " | máximo " + config.getMaximoLibros());
    }
}
