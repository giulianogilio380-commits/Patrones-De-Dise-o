import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Boton {
    private final List<ObservadorClic> observadores = new CopyOnWriteArrayList<>();
    public void suscribir(ObservadorClic o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorClic o) { observadores.remove(o); }
    public void hacerClic() {
        System.out.println("Se hizo clic en el botón.");
        for (ObservadorClic o : observadores) o.alHacerClic();
    }
}
