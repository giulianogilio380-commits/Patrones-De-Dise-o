import java.util.ArrayList;
import java.util.List;

public class Canal {
    private final String identificador;
    private final List<ObservadorCanal> seguidores = new ArrayList<>();

    public Canal(String identificador) {
        this.identificador = identificador;
    }

    public synchronized void suscribir(ObservadorCanal observador) {
        if (!seguidores.contains(observador)) {
            seguidores.add(observador);
        }
    }

    public synchronized void desuscribir(ObservadorCanal observador) {
        seguidores.remove(observador);
    }

    public void publicarVideo(String titulo, String descripcion) {
        Video video = new Video(identificador, titulo, descripcion);
        List<ObservadorCanal> copia;
        synchronized (this) {
            copia = new ArrayList<>(seguidores);
        }
        for (ObservadorCanal observador : copia) {
            observador.recibirVideo(video);
        }
    }
}
