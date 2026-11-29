import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroActividades {
    private static final RegistroActividades INSTANCIA = new RegistroActividades();
    private final List<Actividad> historial = new ArrayList<>();

    private RegistroActividades() {
    }

    public static RegistroActividades getInstancia() {
        return INSTANCIA;
    }

    public synchronized void registrar(String sector, String descripcion) {
        Actividad actividad = new Actividad(LocalDateTime.now(), sector, descripcion);
        historial.add(actividad);
    }

    public synchronized List<Actividad> getHistorial() {
        return new ArrayList<>(historial);
    }

    public synchronized List<Actividad> filtrarPorSector(String sector) {
        List<Actividad> resultado = new ArrayList<>();
        for (Actividad actividad : historial) {
            if (actividad.sector().equalsIgnoreCase(sector)) {
                resultado.add(actividad);
            }
        }
        return resultado;
    }

    public synchronized int cantidad() {
        return historial.size();
    }
}
