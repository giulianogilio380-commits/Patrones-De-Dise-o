import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorHumo {
    private final String ubicacion;
    private final List<ObservadorEmergencia> observadores = new CopyOnWriteArrayList<>();
    public SensorHumo(String ubicacion) { this.ubicacion = ubicacion; }
    public void suscribir(ObservadorEmergencia o) { observadores.add(o); }
    public void desuscribir(ObservadorEmergencia o) { observadores.remove(o); }
    public void detectarHumo(int nivel) {
        System.out.println("Sensor en " + ubicacion + ": nivel de humo " + nivel);
        if (nivel > 0) {
            for (ObservadorEmergencia o : observadores) o.atenderAlerta(ubicacion, nivel);
        }
    }
}
