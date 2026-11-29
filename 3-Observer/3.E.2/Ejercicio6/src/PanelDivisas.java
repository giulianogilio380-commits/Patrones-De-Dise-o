public class PanelDivisas implements ObservadorDivisa {
    private final String nombre;
    public PanelDivisas(String nombre) { this.nombre = nombre; }
    public void actualizar(CotizacionDivisa c) {
        System.out.printf("%s: %s $%.2f (%.2f%%)%n", nombre, c.nombre(), c.valor(), c.variacion());
    }
}
