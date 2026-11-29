import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class registroConectores {
    private final ConcurrentHashMap<String, conectorMuestra> creadores = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicInteger> metricas = new ConcurrentHashMap<>();

    public void registrar(String protocolo, conectorMuestra creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("El protocolo y el creador son obligatorios.");
        }

        String clave = protocolo.toLowerCase(Locale.ROOT);
        creadores.put(clave, creador);
        metricas.putIfAbsent(clave, new AtomicInteger(0));
    }

    public Conectores crear(String protocolo, Configuracion configuracion) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un protocolo.");
        }

        String clave = protocolo.toLowerCase(Locale.ROOT);
        conectorMuestra creador = creadores.get(clave);
        if (creador == null) {
            throw new IllegalArgumentException("No existe un creador registrado para: " + protocolo);
        }

        Conectores conector = creador.iniciarConector(configuracion);
        metricas.get(clave).incrementAndGet();
        return conector;
    }

    public int getCantidadCreados(String protocolo) {
        if (protocolo == null) {
            return 0;
        }
        AtomicInteger cantidad = metricas.get(protocolo.toLowerCase(Locale.ROOT));
        return cantidad == null ? 0 : cantidad.get();
    }
}
