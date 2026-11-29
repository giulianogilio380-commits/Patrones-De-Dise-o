public class CreadorI2C extends CreadorSensor {
    @Override
    protected Sensor crearProducto(ConfiguracionSensor configuracion) {
        return new SensorI2C(configuracion);
    }
}
