public class Venta {
    private final String descripcion;
    private final int cantidad;
    private final double precioUnitario;
    private final double porcentajeImpuesto;

    public Venta(String descripcion, int cantidad, double precioUnitario, double porcentajeImpuesto) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.porcentajeImpuesto = porcentajeImpuesto;
    }

    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getPorcentajeImpuesto() { return porcentajeImpuesto; }
    public double getSubtotal() { return cantidad * precioUnitario; }
    public double getImpuesto() { return getSubtotal() * porcentajeImpuesto / 100.0; }
    public double getTotal() { return getSubtotal() + getImpuesto(); }
}
