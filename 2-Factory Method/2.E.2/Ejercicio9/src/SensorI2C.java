public class SensorI2C extends SensorBase {
    public SensorI2C(ConfiguracionSensor configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarDireccion() {
        if (configuracion.getDireccion() < 3 || configuracion.getDireccion() > 119) {
            throw new IllegalArgumentException("La direccion I2C debe estar entre 3 y 119.");
        }
    }

    @Override
    protected String obtenerNombreProtocolo() {
        return "I2C";
    }
}
