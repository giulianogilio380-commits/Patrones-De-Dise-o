public class conectorMqtt extends Conectores {
    public conectorMqtt(Configuracion configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarProtocolo() {
        String direccion = configuracion.getDireccion();
        if (!direccion.startsWith("mqtts://") || !configuracion.isConexionSegura()) {
            throw new IllegalArgumentException("MQTT debe utilizar una direccion mqtts segura.");
        }
    }
}
