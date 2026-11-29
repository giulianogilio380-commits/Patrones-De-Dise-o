/**
 * PRODUCTO (abstracto): comprobante fiscal electronico inmutable.
 * Cada jurisdiccion aporta su propio producto concreto.
 */
public abstract class Comprobantes {
    private final String contenido;
    private final String codigoAutorizacion;
    private final String selloDigital;

    protected Comprobantes(String contenido, String codigoAutorizacion, String selloDigital) {
        this.contenido = contenido;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
    }

    public abstract String getPais();

    public String getContenido() { return contenido; }
    public String getCodigoAutorizacion() { return codigoAutorizacion; }
    public String getSelloDigital() { return selloDigital; }

    public void mostrar() {
        System.out.println("Comprobante fiscal de " + getPais());
        System.out.println(contenido);
        System.out.println("Codigo de autorizacion: " + codigoAutorizacion);
        System.out.println("Firma digital de demostracion: " + selloDigital);
    }
}
