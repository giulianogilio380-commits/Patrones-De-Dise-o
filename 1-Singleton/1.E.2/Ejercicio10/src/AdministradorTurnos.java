import java.util.*;

public class AdministradorTurnos {
    private static volatile AdministradorTurnos instancia;

    private final Set<String> horarios = new TreeSet<>();            // agenda cargada
    private final Map<String, Turno> reservados = new LinkedHashMap<>();

    private AdministradorTurnos() { }

    public static AdministradorTurnos getInstancia() {
        if (instancia == null) {
            synchronized (AdministradorTurnos.class) {
                if (instancia == null) instancia = new AdministradorTurnos();
            }
        }
        return instancia;
    }

    private String clave(String p, String f, String h) { return p + "|" + f + "|" + h; }

    public synchronized void agregarHorario(String profesional, String fecha, String hora) {
        horarios.add(clave(profesional, fecha, hora));
    }

    // Verificación + asignación en una única operación atómica.
    public synchronized boolean reservar(String paciente, String profesional, String fecha, String hora) {
        String k = clave(profesional, fecha, hora);
        if (!horarios.contains(k) || reservados.containsKey(k)) return false;
        reservados.put(k, new Turno(paciente, profesional, fecha, hora));
        return true;
    }

    public synchronized boolean cancelar(String profesional, String fecha, String hora) {
        return reservados.remove(clave(profesional, fecha, hora)) != null;
    }

    /** Turnos ya asignados. */
    public synchronized List<Turno> agenda() { return new ArrayList<>(reservados.values()); }

    /** Horarios cargados que todavía están libres. */
    public synchronized List<String> horariosLibres() {
        List<String> libres = new ArrayList<>();
        for (String k : horarios) if (!reservados.containsKey(k)) libres.add(k.replace('|', ' '));
        return new ArrayList<>(libres);
    }
}
