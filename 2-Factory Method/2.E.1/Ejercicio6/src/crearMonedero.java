public class crearMonedero extends pagoMuestra {
    @Override
    public Pagos crearPago(double monto) {
        if (monto < 100) {
            throw new IllegalArgumentException("El monedero requiere un minimo de $100.");
        }
        return new pagoMonedero();
    }
}
