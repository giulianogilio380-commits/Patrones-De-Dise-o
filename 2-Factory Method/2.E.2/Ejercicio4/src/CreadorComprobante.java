public abstract class CreadorComprobante {
    public abstract GeneradorComprobante crearGenerador();

    public final void emitir(Venta venta) {
        validarVenta(venta);
        GeneradorComprobante generador = crearGenerador();
        generador.generar(venta);
    }

    private void validarVenta(Venta venta) {
        if (venta == null) {
            throw new IllegalArgumentException("La venta es obligatoria.");
        }
        if (venta.getDescripcion() == null || venta.getDescripcion().isBlank()) {
            throw new IllegalArgumentException("La descripcion del producto es obligatoria.");
        }
        if (venta.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (!Double.isFinite(venta.getPrecioUnitario()) || venta.getPrecioUnitario() <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo y valido.");
        }
        if (!Double.isFinite(venta.getPorcentajeImpuesto())
                || venta.getPorcentajeImpuesto() < 0 || venta.getPorcentajeImpuesto() > 100) {
            throw new IllegalArgumentException("El impuesto debe estar entre 0 y 100.");
        }
    }
}
