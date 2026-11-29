public class pagoTransferencia extends Pagos {
    @Override
    public ComprobantePago cobrar(double monto) {
        return new ComprobantePago("Transferencia bancaria", monto, monto);
    }
}
