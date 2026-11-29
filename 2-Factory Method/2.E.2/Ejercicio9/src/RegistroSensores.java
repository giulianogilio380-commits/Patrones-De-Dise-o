import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class RegistroSensores {
    private final ConcurrentMap<String, CreadorSensor> creadores = new ConcurrentHashMap<>();

    public void registrar(String protocolo, CreadorSensor creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("Protocolo y creador son obligatorios.");
        }
        creadores.put(protocolo.toUpperCase(), creador);
    }

    public Sensor crear(String protocolo, ConfiguracionSensor configuracion) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar el protocolo.");
        }
        CreadorSensor creador = creadores.get(protocolo.toUpperCase());
        if (creador == null) {
            throw new IllegalArgumentException("Protocolo no registrado: " + protocolo);
        }
        return creador.crearSensor(configuracion);
    }
}
