import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class CuentaRiesgo {
    private final String cuenta;
    private String nivel;
    private final CopyOnWriteArrayList<ObservadorRegulatorio> observadores = new CopyOnWriteArrayList<>();
    private final List<RegistroAuditoria> registros = new ArrayList<>();
    public CuentaRiesgo(String cuenta, String nivel) { this.cuenta = cuenta; this.nivel = nivel; }
    public void suscribir(ObservadorRegulatorio o) {
        if (o == null) throw new IllegalArgumentException("El observador no puede ser null.");
        observadores.addIfAbsent(o);   // atomico: evita duplicados bajo concurrencia
    }
    public void desuscribir(ObservadorRegulatorio o) { observadores.remove(o); }
    public synchronized void cambiarNivel(String nuevoNivel) {
        nivel = nuevoNivel;
        for (ObservadorRegulatorio o : observadores) {
            try {
                o.procesar(cuenta, nivel);
                registros.add(new RegistroAuditoria(o.nombre(), true, "Notificación exitosa", LocalDateTime.now()));
            } catch (Exception e) {
                registros.add(new RegistroAuditoria(o.nombre(), false, (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()), LocalDateTime.now()));
            }
        }
    }
    public synchronized List<RegistroAuditoria> obtenerRegistros() { return List.copyOf(registros); }
}
