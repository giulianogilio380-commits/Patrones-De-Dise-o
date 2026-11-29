public class conectorHttp extends Conectores {
    public conectorHttp(Configuracion configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarProtocolo() {
        if (!configuracion.getDireccion().startsWith("https://")
                || !configuracion.isConexionSegura()) {
            throw new IllegalArgumentException("HTTP debe utilizar una direccion HTTPS segura.");
        }
    }
}
