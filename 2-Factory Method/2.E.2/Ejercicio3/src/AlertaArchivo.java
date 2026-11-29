import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class AlertaArchivo implements Alerta {
    private final Path archivo;

    public AlertaArchivo(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un archivo de registro.");
        }
        archivo = Path.of(nombreArchivo);
    }

    @Override
    public void enviar(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio.");
        }
        try {
            Files.writeString(archivo, mensaje + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Alerta guardada en " + archivo + ".");
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar la alerta.", e);
        }
    }
}
