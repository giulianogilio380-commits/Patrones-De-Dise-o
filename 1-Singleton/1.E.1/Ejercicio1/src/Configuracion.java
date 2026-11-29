import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {
    private static final Configuracion INSTANCIA = new Configuracion();
    private final Properties parametros = new Properties();

    private Configuracion() {
        try (FileInputStream archivo = new FileInputStream("configuracion.properties")) {
            parametros.load(archivo);
            System.out.println("Configuración cargada correctamente.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo cargar el archivo configuracion.properties", e);
        }
    }

    public static Configuracion getInstance() {
        return INSTANCIA;
    }

    public synchronized String getValor(String clave) {
        return parametros.getProperty(clave);
    }

    public synchronized void setValor(String clave, String valor) {
        if (clave == null || clave.isBlank() || valor == null) {
            throw new IllegalArgumentException("La clave y el valor son obligatorios.");
        }
        parametros.setProperty(clave, valor);
    }
}
