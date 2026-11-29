import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorLuz {
    private final List<ObservadorLuz> observadores = new CopyOnWriteArrayList<>();
    private int intensidad;
    public void suscribir(ObservadorLuz o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorLuz o) { observadores.remove(o); }
    public void medir(int nuevaIntensidad) {
        if (nuevaIntensidad < 0 || nuevaIntensidad > 100) return;
        intensidad = nuevaIntensidad;
        System.out.println("Luminosidad exterior: " + intensidad + "%");
        for (ObservadorLuz o : observadores) o.cambiarIluminacion(intensidad);
    }
}
