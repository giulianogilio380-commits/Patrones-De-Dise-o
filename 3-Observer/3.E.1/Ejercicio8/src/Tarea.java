import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Tarea {
    private final String nombre;
    private String estado = "Pendiente";
    private final List<ObservadorTarea> observadores = new CopyOnWriteArrayList<>();
    public Tarea(String nombre) { this.nombre = nombre; }
    public void suscribir(ObservadorTarea o) { observadores.add(o); }
    public void desuscribir(ObservadorTarea o) { observadores.remove(o); }
    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        for (ObservadorTarea o : observadores) o.cambioEstado(nombre, estado);
    }
}
