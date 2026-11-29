import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MotorReproductor {
    private final List<ObservadorReproductor> observadores = new CopyOnWriteArrayList<>();
    private String cancion = "Sin canción";
    private String estado = "Detenido";

    public void suscribir(ObservadorReproductor o) { observadores.add(o); }
    public void desuscribir(ObservadorReproductor o) { observadores.remove(o); }
    public void cambiarReproduccion(String cancion, String estado) {
        this.cancion = cancion;
        this.estado = estado;
        notificar();
    }
    public void cambiarEstado(String estado) {
        this.estado = estado;
        notificar();
    }
    private void notificar() {
        for (ObservadorReproductor o : observadores) o.actualizar(cancion, estado);
    }
}
