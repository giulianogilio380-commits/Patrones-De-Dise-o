public class PedidoEnvio {
    private final TipoEnvio tipoEnvio;
    private final double pesoKg;
    private final double distanciaKm;
    private final String provincia;
    private final String codigoPostal;
    private final String codigoSucursal;

    public PedidoEnvio(TipoEnvio tipoEnvio, double pesoKg, double distanciaKm,
                       String provincia, String codigoPostal, String codigoSucursal) {
        this.tipoEnvio = tipoEnvio;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;
        this.codigoSucursal = codigoSucursal;
    }

    public TipoEnvio getTipoEnvio() { return tipoEnvio; }
    public double getPesoKg() { return pesoKg; }
    public double getDistanciaKm() { return distanciaKm; }
    public String getProvincia() { return provincia; }
    public String getCodigoPostal() { return codigoPostal; }
    public String getCodigoSucursal() { return codigoSucursal; }
}
