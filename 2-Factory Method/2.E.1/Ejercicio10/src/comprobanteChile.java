/** PRODUCTO CONCRETO: comprobante emitido bajo la normativa chilena. */
public final class comprobanteChile extends Comprobantes {
    public comprobanteChile(String contenido, String codigoAutorizacion, String selloDigital) {
        super(contenido, codigoAutorizacion, selloDigital);
    }

    @Override
    public String getPais() { return "Chile"; }

    @Override
    public void mostrar() {
        System.out.println("DOCUMENTO TRIBUTARIO ELECTRONICO - CHILE (DTE)");
        super.mostrar();
    }
}
