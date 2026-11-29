import java.io.IOException;

public interface Almacenamiento {
    void guardar(String nombreArchivo, String contenido) throws IOException;
    String recuperar(String nombreArchivo) throws IOException;
}
