public abstract class Aviso {

    public abstract Notificacion crearNotificacion();

    // Lógica de negocio desacoplada de la implementación concreta
    public void procesarEnvio(String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(mensaje);
    }
}
