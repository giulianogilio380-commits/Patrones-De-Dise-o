public class crearTransferencia extends pagoMuestra {
    @Override
    public Pagos crearPago(double monto) {
        if (monto < 500) {
            throw new IllegalArgumentException("La transferencia requiere un minimo de $500.");
        }
        return new pagoTransferencia();
    }
}
