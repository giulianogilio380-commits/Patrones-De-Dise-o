import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Marcador {
    private final List<ObservadorPuntuacion> observadores = new CopyOnWriteArrayList<>();
    private int puntos;
    public void suscribir(ObservadorPuntuacion o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorPuntuacion o) { observadores.remove(o); }
    public void sumarPuntos(int cantidad) {
        if (cantidad <= 0) return;
        puntos += cantidad;
        for (ObservadorPuntuacion o : observadores) o.actualizar(puntos);
    }
    public int getPuntos() { return puntos; }
}
