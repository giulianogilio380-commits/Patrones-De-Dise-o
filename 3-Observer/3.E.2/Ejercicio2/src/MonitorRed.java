import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MonitorRed {
    private final List<ObservadorRed> observadores = new CopyOnWriteArrayList<>();
    private String estado = "Desconectado";
    public void suscribir(ObservadorRed o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorRed o) { observadores.remove(o); }
    public void cambiarEstado(String nuevoEstado) {
        if (!nuevoEstado.equals("Conectado") && !nuevoEstado.equals("Desconectado") && !nuevoEstado.equals("Intermitente")) {
            System.out.println("Estado no válido."); return;
        }
        if (!estado.equals(nuevoEstado)) {
            estado = nuevoEstado;
            for (ObservadorRed o : observadores) o.actualizar(estado);
        }
    }
}
