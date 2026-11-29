public class ConfiguracionBiblioteca {
    private static final ConfiguracionBiblioteca INSTANCIA = new ConfiguracionBiblioteca();
    private String nombre = "Biblioteca Central";
    private int maximoLibros = 5;
    private int plazoDevolucion = 14;
    private ConfiguracionBiblioteca() {}
    public static ConfiguracionBiblioteca getInstancia() { return INSTANCIA; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío"); this.nombre = nombre; }
    public int getMaximoLibros() { return maximoLibros; }
    public void setMaximoLibros(int valor) { if (valor <= 0) throw new IllegalArgumentException("Debe ser positivo"); maximoLibros = valor; }
    public int getPlazoDevolucion() { return plazoDevolucion; }
    public void setPlazoDevolucion(int valor) { if (valor <= 0) throw new IllegalArgumentException("Debe ser positivo"); plazoDevolucion = valor; }
}
