public class Email  implements  Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[EMAIL] Enviando correo electrónico: " + mensaje);
    }
}