import java.time.LocalDateTime;

public class Logger {
    private static final Logger INSTANCIA = new Logger();

    private Logger() {
    }

    public static Logger getInstance() {
        return INSTANCIA;
    }

    public void info(String mensaje) {
        registrar("INFO", mensaje);
    }

    public void warning(String mensaje) {
        registrar("WARNING", mensaje);
    }

    public void error(String mensaje) {
        registrar("ERROR", mensaje);
    }

    private synchronized void registrar(String nivel, String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío.");
        }
        System.out.println(LocalDateTime.now() + " " + nivel + ": " + mensaje);
    }
}
