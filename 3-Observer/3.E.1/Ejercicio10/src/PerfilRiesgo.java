import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class PerfilRiesgo {
    private final String cliente;
    private String nivel;
    private final CopyOnWriteArrayList<ObservadorRiesgo> observadores = new CopyOnWriteArrayList<>();
    private final List<ResultadoAuditoria> auditoria = new ArrayList<>();

    public PerfilRiesgo(String cliente, String nivel) { this.cliente = cliente; this.nivel = nivel; }
    public void suscribir(ObservadorRiesgo o) {
        if (o == null) throw new IllegalArgumentException("El observador no puede ser null.");
        observadores.addIfAbsent(o);   // atomico: evita duplicados bajo concurrencia
    }
    public void desuscribir(ObservadorRiesgo o) { observadores.remove(o); }
    public synchronized void cambiarNivel(String nuevoNivel) {
        nivel = nuevoNivel;
        for (ObservadorRiesgo o : observadores) {
            try {
                o.procesar(cliente, nivel);
                auditoria.add(new ResultadoAuditoria(o.obtenerNombre(), true, "Procesado", LocalDateTime.now()));
            } catch (Exception e) {
                auditoria.add(new ResultadoAuditoria(o.obtenerNombre(), false, (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()), LocalDateTime.now()));
            }
        }
    }
    public synchronized List<ResultadoAuditoria> obtenerAuditoria() {
        return List.copyOf(auditoria);
    }
}
