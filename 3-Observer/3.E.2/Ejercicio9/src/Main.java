public class Main {
    public static void main(String[] args) {
        BusAlertas bus = new BusAlertas();
        bus.suscribir("CPU", new ServicioContingencia("Escalado de CPU"));
        bus.suscribir("DISCO", new ServicioContingencia("Almacenamiento"));
        bus.publicar(new AlertaServidor("CPU", 3, "Uso de CPU al 90%"));
        bus.publicar(new AlertaServidor("DISCO", 5, "Fallo de disco detectado"));
        bus.cerrar();
    }
}
