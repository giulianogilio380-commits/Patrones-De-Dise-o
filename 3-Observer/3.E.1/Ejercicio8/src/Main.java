public class Main {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Diseñar pantalla de inicio");
        tarea.suscribir(new NotificadorCorreo());
        tarea.suscribir(new Estadisticas());
        tarea.cambiarEstado("En progreso");
        tarea.cambiarEstado("Finalizada");
    }
}
