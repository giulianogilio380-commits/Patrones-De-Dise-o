/** PRODUCTO CONCRETO: comprobante emitido bajo la normativa argentina. */
public final class comprobanteArgentina extends Comprobantes {
    public comprobanteArgentina(String contenido, String codigoAutorizacion, String selloDigital) {
        super(contenido, codigoAutorizacion, selloDigital);
    }

    @Override
    public String getPais() { return "Argentina"; }

    @Override
    public void mostrar() {
        System.out.println("FACTURA ELECTRONICA - ARGENTINA (CAE)");
        super.mostrar();
    }
}
