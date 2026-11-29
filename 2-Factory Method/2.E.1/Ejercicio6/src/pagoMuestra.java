public abstract class pagoMuestra {
    public abstract Pagos crearPago(double monto);

    public void procesarPago(double monto) {
        if (!Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        Pagos pago = crearPago(monto);
        ComprobantePago comprobante = pago.cobrar(monto);
        comprobante.mostrar();
    }
}
