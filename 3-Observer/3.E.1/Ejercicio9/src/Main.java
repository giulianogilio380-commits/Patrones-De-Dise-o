public class Main {
    public static void main(String[] args) {
        BusEventos bus = new BusEventos();
        bus.suscribir("UsuarioRegistrado", new ServicioUsuarios());
        bus.suscribir("PagoAprobado", new ServicioPagos());
        bus.publicar(new Evento("UsuarioRegistrado", "Usuario 25 creado"));
        bus.publicar(new Evento("PagoAprobado", "Pago #800 aprobado"));
        bus.cerrar();
    }
}
