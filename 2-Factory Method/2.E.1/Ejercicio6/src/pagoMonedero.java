public class pagoMonedero extends Pagos {
    @Override
    public ComprobantePago cobrar(double monto) {
        double total = monto * 0.98; // Descuento del 2 %
        return new ComprobantePago("Monedero digital", monto, total);
    }
}
