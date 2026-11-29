public class CreadorModBus extends CreadorSensor {
    @Override
    protected Sensor crearProducto(ConfiguracionSensor configuracion) {
        return new SensorModBus(configuracion);
    }
}
