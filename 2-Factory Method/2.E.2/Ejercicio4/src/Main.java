public class Main {
    public static void main(String[] args) {
        Venta venta = new Venta("Teclado", 2, 15000, 21);

        CreadorComprobante creador = new CreadorTicket();
        creador.emitir(venta);

        System.out.println();

        creador = new CreadorPdf();
        creador.emitir(venta);
    }
}
