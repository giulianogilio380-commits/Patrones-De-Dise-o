public class PanelInversor implements ObservadorCotizacion {
    private final String nombre;
    public PanelInversor(String nombre) { this.nombre = nombre; }
    public void actualizar(Cotizacion c) {
        System.out.printf("%s: %s $%.2f (%.2f%%)%n", nombre, c.activo(), c.precio(), c.variacion());
    }
}
