public class conectorCoap extends Conectores {
    public conectorCoap(Configuracion configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarProtocolo() {
        if (!configuracion.getDireccion().startsWith("coaps://")
                || !configuracion.isConexionSegura()) {
            throw new IllegalArgumentException("CoAP debe utilizar una direccion coaps segura.");
        }
    }
}
