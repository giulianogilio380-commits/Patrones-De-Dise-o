public class SensorModBus extends SensorBase {
    public SensorModBus(ConfiguracionSensor configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarDireccion() {
        if (configuracion.getDireccion() < 1 || configuracion.getDireccion() > 247) {
            throw new IllegalArgumentException("La direccion ModBus debe estar entre 1 y 247.");
        }
    }

    @Override
    protected String obtenerNombreProtocolo() {
        return "ModBus";
    }
}
