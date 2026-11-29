public class AvisoSMS extends Aviso{
    @Override
    public Notificacion crearNotificacion() {
        return new SMS();
    }
}
