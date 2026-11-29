public class Main {
    public static void main(String[] args) {
        // El cliente solo conoce al creador abstracto y al producto abstracto.
        comprobanteMuestra creador;

        creador = new crearArgentina();
        Comprobantes factura = creador.emitirComprobante(new DatosFiscales(
                "Argentina", "20123456789", "Comercio Ejemplo", "Cliente Ejemplo", 15000.0));
        factura.mostrar();

        System.out.println();

        creador = new crearChile();
        Comprobantes dte = creador.emitirComprobante(new DatosFiscales(
                "Chile", "12345678-5", "Comercio Ejemplo", "Cliente Ejemplo", 25000.0));
        dte.mostrar();

        System.out.println();

        // Identificacion invalida para la jurisdiccion: NO se crea el comprobante.
        try {
            new crearArgentina().emitirComprobante(new DatosFiscales(
                    "Argentina", "123", "Comercio Ejemplo", "Cliente Ejemplo", 100.0));
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        // Datos obligatorios ausentes: ni siquiera se puede armar la solicitud.
        try {
            new DatosFiscales("Chile", " ", "Comercio Ejemplo", "Cliente Ejemplo", 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
