import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Simulacion sencilla de un almacenamiento en la nube.
public class AlmacenamientoNube implements Almacenamiento {
    private final String nombreServicio;
    private final ConcurrentMap<String, String> archivos = new ConcurrentHashMap<>();

    public AlmacenamientoNube(String nombreServicio) {
        if (nombreServicio == null || nombreServicio.isBlank()) {
            throw new IllegalArgumentException("Debe indicar el servicio de nube.");
        }
        this.nombreServicio = nombreServicio;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) {
        validarNombre(nombreArchivo);
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido no puede ser nulo.");
        }
        archivos.put(nombreArchivo, contenido);
        System.out.println("Archivo guardado en " + nombreServicio + ".");
    }

    @Override
    public String recuperar(String nombreArchivo) {
        validarNombre(nombreArchivo);
        String contenido = archivos.get(nombreArchivo);
        if (contenido == null) {
            throw new IllegalArgumentException("No existe el archivo en la nube.");
        }
        return contenido;
    }

    private void validarNombre(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("El nombre del archivo es obligatorio.");
        }
    }
}
