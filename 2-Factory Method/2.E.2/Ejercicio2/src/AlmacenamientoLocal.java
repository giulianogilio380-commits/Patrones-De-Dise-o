import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AlmacenamientoLocal implements Almacenamiento {
    private final Path carpeta;

    public AlmacenamientoLocal(String nombreCarpeta) throws IOException {
        this.carpeta = Path.of(nombreCarpeta).toAbsolutePath().normalize();
        Files.createDirectories(carpeta);
    }

    private Path obtenerRuta(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("El nombre del archivo es obligatorio.");
        }

        Path ruta = carpeta.resolve(nombreArchivo).normalize();
        if (!ruta.startsWith(carpeta)) {
            throw new IllegalArgumentException("La ruta del archivo no es valida.");
        }
        return ruta;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) throws IOException {
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido no puede ser nulo.");
        }
        Files.writeString(obtenerRuta(nombreArchivo), contenido);
    }

    @Override
    public String recuperar(String nombreArchivo) throws IOException {
        return Files.readString(obtenerRuta(nombreArchivo));
    }
}
