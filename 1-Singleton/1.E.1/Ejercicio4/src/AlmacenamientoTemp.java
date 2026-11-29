import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoTemp {
    private static AlmacenamientoTemp instance;
    private final Map<String, String> datos;

    private AlmacenamientoTemp() {
        datos = new HashMap<>();
    }

    // La instancia se crea recién cuando se solicita por primera vez.
    public static synchronized AlmacenamientoTemp getInstance() {
        if (instance == null) {
            instance = new AlmacenamientoTemp();
        }
        return instance;
    }

    public synchronized void almacenar(String clave, String valor) {
        validarClave(clave);
        if (valor == null) {
            throw new IllegalArgumentException("El valor no puede ser null.");
        }
        if (datos.containsKey(clave)) {
            System.out.println("Error: la clave ya existe. Utilice actualizar().");
            return;
        }
        datos.put(clave, valor);
        System.out.println("Clave y dato ingresados con éxito.");
    }

    public synchronized String recuperar(String clave) {
        validarClave(clave);
        if (!datos.containsKey(clave)) {
            return "No se encontró esa clave.";
        }
        return datos.get(clave);
    }

    public synchronized void eliminar(String clave) {
        validarClave(clave);
        if (datos.remove(clave) != null) {
            System.out.println("Registro eliminado con éxito.");
        } else {
            System.out.println("No se encontró esa clave.");
        }
    }

    public synchronized boolean existencia(String clave) {
        validarClave(clave);
        return datos.containsKey(clave);
    }

    public synchronized void actualizar(String clave, String nuevoValor) {
        validarClave(clave);
        if (nuevoValor == null) {
            throw new IllegalArgumentException("El valor no puede ser null.");
        }
        if (!datos.containsKey(clave)) {
            System.out.println("No se encontró esa clave.");
            return;
        }
        datos.put(clave, nuevoValor);
        System.out.println("Se modificó con éxito.");
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede estar vacía.");
        }
    }
}
