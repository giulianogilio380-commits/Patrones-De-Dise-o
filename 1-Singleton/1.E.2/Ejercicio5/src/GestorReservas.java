import java.util.*;
public class GestorReservas {
    private static volatile GestorReservas instancia;
    private final Set<String> socios = new LinkedHashSet<>();
    private static final int CUPOS = 10;
    private GestorReservas() {
    }
    public static GestorReservas getInstancia() {
        if (instancia == null) {
            synchronized (GestorReservas.class) {
                if (instancia == null) instancia = new GestorReservas();
            }
        }
        return instancia;
    }
    public synchronized boolean reservar(String socio) {
        if (socios.size() >= CUPOS || socios.contains(socio)) return false;
        socios.add(socio);
        return true;
    }
    public synchronized boolean cancelar(String socio) {
        return socios.remove(socio);
    }
    public synchronized int disponibles() {
        return CUPOS - socios.size();
    }
    public synchronized Set<String> getReservas() {
        return Set.copyOf(socios);
    }
}
