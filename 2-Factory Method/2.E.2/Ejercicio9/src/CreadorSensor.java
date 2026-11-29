public abstract class CreadorSensor {
    protected abstract Sensor crearProducto(ConfiguracionSensor configuracion);

    public final Sensor crearSensor(ConfiguracionSensor configuracion) {
        try {
            Sensor sensor = crearProducto(configuracion);
            sensor.inicializar();
            return sensor;
        } catch (RuntimeException e) {
            throw new IllegalStateException("No se pudo inicializar el sensor: " + e.getMessage(), e);
        }
    }
}
