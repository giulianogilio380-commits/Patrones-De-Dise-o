public class ComprobantePago {
    private final String medio;
    private final double montoOriginal;
    private final double total;

    public ComprobantePago(String medio, double montoOriginal, double total) {
        this.medio = medio;
        this.montoOriginal = montoOriginal;
        this.total = total;
    }

    public void mostrar() {
        System.out.println("Comprobante de pago");
        System.out.println("Medio: " + medio);
        System.out.println("Monto original: $" + montoOriginal);
        System.out.println("Total cobrado: $" + total);
        System.out.println("-------------------------");
    }
}
