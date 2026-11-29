public class ServicioPagos implements ObservadorEvento {
    public void recibir(Evento evento) {
        System.out.println("Servicio de pagos procesó: " + evento.datos());
    }
}
