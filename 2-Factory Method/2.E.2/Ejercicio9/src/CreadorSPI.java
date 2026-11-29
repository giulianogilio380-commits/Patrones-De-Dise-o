public class CreadorSPI extends CreadorSensor {
    @Override
    protected Sensor crearProducto(ConfiguracionSensor configuracion) {
        return new SensorSPI(configuracion);
    }
}
