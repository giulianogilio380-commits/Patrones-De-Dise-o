public class AvisoEmail extends Aviso{
    @Override
    public Notificacion crearNotificacion() {
        return new Email();
    }
}
