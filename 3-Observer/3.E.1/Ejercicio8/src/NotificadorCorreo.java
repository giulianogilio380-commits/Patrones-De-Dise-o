public class NotificadorCorreo implements ObservadorTarea {
    public void cambioEstado(String nombre, String estado) {
        System.out.println("Correo simulado: la tarea " + nombre + " ahora está " + estado);
    }
}
