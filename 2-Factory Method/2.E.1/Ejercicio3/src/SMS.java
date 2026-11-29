public class SMS implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[SMS] Enviando mensaje de texto: " + mensaje);
    }
}
