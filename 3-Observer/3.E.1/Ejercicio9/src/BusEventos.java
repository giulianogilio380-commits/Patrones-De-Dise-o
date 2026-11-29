import java.util.*;
import java.util.concurrent.*;

public class BusEventos {
    private final Map<String, CopyOnWriteArrayList<ObservadorEvento>> suscriptores = new ConcurrentHashMap<>();
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(2);

    public void suscribir(String tipo, ObservadorEvento o) {
        suscriptores.computeIfAbsent(tipo, k -> new CopyOnWriteArrayList<>()).addIfAbsent(o);
    }
    public void desuscribir(String tipo, ObservadorEvento o) {
        List<ObservadorEvento> lista = suscriptores.get(tipo);
        if (lista != null) lista.remove(o);
    }
    public void publicar(Evento evento) {
        List<ObservadorEvento> lista = suscriptores.getOrDefault(evento.tipo(), new CopyOnWriteArrayList<>());
        for (ObservadorEvento o : lista) {
            ejecutor.submit(() -> {
                try { o.recibir(evento); }
                catch (RuntimeException e) {
                    System.out.println("Error en un observador: " + e.getMessage());
                }
            });
        }
    }
    public void cerrar() {
        ejecutor.shutdown();
        try {
            if (!ejecutor.awaitTermination(3, TimeUnit.SECONDS)) ejecutor.shutdownNow();
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
