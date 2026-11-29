public class Main {
    public static void main(String[] args) {
        // El cliente trabaja con la abstracción de la fábrica
        Aviso noti;

        // 1. Envío por Correo Electrónico
        noti = new AvisoEmail();
        noti.procesarEnvio("Su factura mensual ya está disponible.");

        // 2. Envío por SMS
        noti = new AvisoSMS();
        noti.procesarEnvio("Su código de verificación es 482910.");

        // Alternativa: obteniendo la interfaz directamente desde la fábrica
        Notificacion alertaDirecta = noti.crearNotificacion();
        alertaDirecta.enviar("Alerta de inicio de sesión detectado.");
    }
}