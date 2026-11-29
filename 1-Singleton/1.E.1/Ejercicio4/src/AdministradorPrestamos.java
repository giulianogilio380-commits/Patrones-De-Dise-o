import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AdministradorPrestamos {
    private static final AdministradorPrestamos INSTANCIA = new AdministradorPrestamos();
    private final Map<String, Prestamo> activos = new LinkedHashMap<>();

    private AdministradorPrestamos() {
    }

    public static AdministradorPrestamos getInstancia() {
        return INSTANCIA;
    }

    public synchronized void prestar(String ejemplar, String socio) {
        if (activos.containsKey(ejemplar)) {
            throw new IllegalStateException("Ejemplar ya prestado");
        }
        Prestamo prestamo = new Prestamo(ejemplar, socio, LocalDate.now());
        activos.put(ejemplar, prestamo);
        System.out.println("Préstamo registrado: " + ejemplar + " para " + socio);
    }

    public synchronized void devolver(String ejemplar) {
        if (activos.remove(ejemplar) == null) {
            throw new IllegalStateException("No existe préstamo activo");
        }
        System.out.println("Devuelto: " + ejemplar);
    }

    public synchronized List<Prestamo> porSocio(String socio) {
        List<Prestamo> resultado = new ArrayList<>();
        for (Prestamo prestamo : activos.values()) {
            if (prestamo.socio().equalsIgnoreCase(socio)) {
                resultado.add(prestamo);
            }
        }
        return resultado;
    }
}
