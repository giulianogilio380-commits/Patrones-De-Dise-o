public class Main {
    public static void main(String[] args) {
        pagoMuestra creador;

        // 1. Pagar con tarjeta
        creador = new crearTarjeta();
        creador.procesarPago(2500);

        // 2. Pagar con transferencia
        creador = new crearTransferencia();
        creador.procesarPago(800);

        // 3. Pagar con monedero digital
        creador = new crearMonedero();
        creador.procesarPago(300);
    }
}
