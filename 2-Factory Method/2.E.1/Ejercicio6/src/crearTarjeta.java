public class crearTarjeta extends pagoMuestra {
    @Override
    public Pagos crearPago(double monto) {
        if (monto < 1000) {
            throw new IllegalArgumentException("La tarjeta requiere un minimo de $1000.");
        }
        return new pagoTarjeta();
    }
}
