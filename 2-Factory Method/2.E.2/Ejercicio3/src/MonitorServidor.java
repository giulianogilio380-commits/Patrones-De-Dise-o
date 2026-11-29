public class MonitorServidor {
    private final Alerta alerta;

    public MonitorServidor(CreadorAlerta creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador de alertas es obligatorio.");
        }
        alerta = creador.crearAlerta();
    }

    public void generarAlerta(String mensaje) {
        alerta.enviar(mensaje);
    }
}
