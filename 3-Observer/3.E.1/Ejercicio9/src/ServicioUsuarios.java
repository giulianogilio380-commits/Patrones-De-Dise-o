public class ServicioUsuarios implements ObservadorEvento {
    public void recibir(Evento evento) {
        System.out.println("Servicio de usuarios procesó: " + evento.datos());
    }
}
