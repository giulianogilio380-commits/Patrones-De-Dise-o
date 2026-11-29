public class pagoTarjeta extends Pagos {
    @Override
    public ComprobantePago cobrar(double monto) {
        double total = monto * 1.05; // Recargo del 5 %
        return new ComprobantePago("Tarjeta de credito", monto, total);
    }
}
