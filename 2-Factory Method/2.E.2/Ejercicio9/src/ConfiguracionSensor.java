public class ConfiguracionSensor {
    private final String bus;
    private final int direccion;
    private final int frecuenciaHz;

    public ConfiguracionSensor(String bus, int direccion, int frecuenciaHz) {
        if (bus == null || bus.isBlank()) {
            throw new IllegalArgumentException("El bus o puerto es obligatorio.");
        }
        if (frecuenciaHz < 1 || frecuenciaHz > 1000) {
            throw new IllegalArgumentException("La frecuencia debe estar entre 1 y 1000 Hz.");
        }
        this.bus = bus;
        this.direccion = direccion;
        this.frecuenciaHz = frecuenciaHz;
    }

    public String getBus() { return bus; }
    public int getDireccion() { return direccion; }
    public int getFrecuenciaHz() { return frecuenciaHz; }
}
