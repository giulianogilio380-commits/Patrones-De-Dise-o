import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PlataformaCanales {
    private final Map<String, Canal> canales = new ConcurrentHashMap<>();

    public void suscribir(String idCanal, ObservadorCanal usuario) {
        validarCanal(idCanal);
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null.");
        }
        Canal canal = obtenerCanal(idCanal);
        canal.suscribir(usuario);
    }

    public void desuscribir(String idCanal, ObservadorCanal usuario) {
        validarCanal(idCanal);
        Canal canal = canales.get(idCanal);
        if (canal != null) {
            canal.desuscribir(usuario);
        }
    }

    public void publicarVideo(String idCanal, String titulo, String descripcion) {
        validarCanal(idCanal);
        Canal canal = canales.get(idCanal);
        System.out.println("Nuevo video en " + idCanal + ": " + titulo);
        if (canal == null) {
            return;
        }
        canal.publicarVideo(titulo, descripcion);
    }

    private Canal obtenerCanal(String idCanal) {
        Canal canal = canales.get(idCanal);
        if (canal == null) {
            Canal nuevo = new Canal(idCanal);
            Canal anterior = canales.putIfAbsent(idCanal, nuevo);
            canal = anterior == null ? nuevo : anterior;
        }
        return canal;
    }

    private void validarCanal(String idCanal) {
        if (idCanal == null || idCanal.isBlank()) {
            throw new IllegalArgumentException("El identificador del canal es obligatorio.");
        }
    }
}
