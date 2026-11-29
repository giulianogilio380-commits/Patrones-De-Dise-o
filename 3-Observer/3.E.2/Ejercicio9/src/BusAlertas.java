import java.util.*;
import java.util.concurrent.*;

public class BusAlertas {
    private final Map<String, CopyOnWriteArrayList<ObservadorAlerta>> suscriptores = new ConcurrentHashMap<>();
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(3);
    public void suscribir(String tipo, ObservadorAlerta o) {
        suscriptores.computeIfAbsent(tipo, k -> new CopyOnWriteArrayList<>()).addIfAbsent(o);
    }
    public void desuscribir(String tipo, ObservadorAlerta o) {
        List<ObservadorAlerta> lista = suscriptores.get(tipo);
        if (lista != null) lista.remove(o);
    }
    public void publicar(AlertaServidor alerta) {
        for (ObservadorAlerta o : suscriptores.getOrDefault(alerta.tipo(), new CopyOnWriteArrayList<>())) {
            ejecutor.submit(() -> {
                try { o.recibir(alerta); }
                catch (RuntimeException e) { System.out.println("Fallo aislado: " + e.getMessage()); }
            });
        }
    }
    public void cerrar() {
        ejecutor.shutdown();
        try {
            if (!ejecutor.awaitTermination(3, TimeUnit.SECONDS)) ejecutor.shutdownNow();
        } catch (InterruptedException e) {
            ejecutor.shutdownNow(); Thread.currentThread().interrupt();
        }
    }
}
