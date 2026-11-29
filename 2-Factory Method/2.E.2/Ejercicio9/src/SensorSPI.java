public class SensorSPI extends SensorBase {
    public SensorSPI(ConfiguracionSensor configuracion) {
        super(configuracion);
    }

    @Override
    protected void validarDireccion() {
        if (configuracion.getDireccion() < 0 || configuracion.getDireccion() > 15) {
            throw new IllegalArgumentException("El selector SPI debe estar entre 0 y 15.");
        }
    }

    @Override
    protected String obtenerNombreProtocolo() {
        return "SPI";
    }
}
