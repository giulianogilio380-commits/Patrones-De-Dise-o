import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class ColectorMetricas {
    private static final ColectorMetricas INSTANCIA = new ColectorMetricas();
    private static final int LIMITE = 1000;

    private final ConcurrentHashMap<String, LongAdder> contadores = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, LongAdder> latencias = new ConcurrentHashMap<>();
    private final AtomicInteger operaciones = new AtomicInteger();

    private ColectorMetricas() {
    }

    public static ColectorMetricas getInstancia() {
        return INSTANCIA;
    }

    public void incrementar(String nombre) {
        validarNombre(nombre);
        contadores.computeIfAbsent(nombre, clave -> new LongAdder()).increment();
        controlarCapacidad();
    }

    public void registrarLatencia(String nombre, long milisegundos) {
        validarNombre(nombre);
        if (milisegundos < 0) {
            throw new IllegalArgumentException("La latencia no puede ser negativa.");
        }
        latencias.computeIfAbsent(nombre, clave -> new LongAdder()).add(milisegundos);
        controlarCapacidad();
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la métrica es obligatorio.");
        }
    }

    // El trabajo habitual se realiza con estructuras concurrentes.
    // El bloqueo se utiliza solamente cuando se alcanza el límite.
    private void controlarCapacidad() {
        if (operaciones.incrementAndGet() >= LIMITE) {
            synchronized (this) {
                if (operaciones.get() >= LIMITE) {
                    contadores.clear();
                    latencias.clear();
                    operaciones.set(0);
                    System.out.println("Se limpiaron las métricas al alcanzar " + LIMITE + " registros.");
                }
            }
        }
    }

    public String exportar() {
        StringBuilder resumen = new StringBuilder();
        resumen.append("CONTADORES\n");
        contadores.forEach((nombre, valor) ->
                resumen.append(nombre).append(" = ").append(valor.sum()).append('\n'));

        resumen.append("LATENCIAS ACUMULADAS (ms)\n");
        latencias.forEach((nombre, valor) ->
                resumen.append(nombre).append(" = ").append(valor.sum()).append('\n'));

        return resumen.toString();
    }
}
