import java.util.ArrayList;
import java.util.List;

public class Sujeto {
    private final List<Observador> observadores = new ArrayList<>();

    public void suscribir(Observador observador) {
        if (!observadores.contains(observador)) observadores.add(observador);
    }
    public void desuscribir(Observador observador) {
        observadores.remove(observador);
    }
    protected void notificar(double temperatura) {
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizar(temperatura);
        }
    }
}
