public class Main {
    public static void main(String[] args) {
        MonitorRed monitor = new MonitorRed();
        monitor.suscribir(new IconoRed());
        monitor.suscribir(new TextoEstado());
        monitor.cambiarEstado("Conectado");
        monitor.cambiarEstado("Intermitente");
        monitor.cambiarEstado("Desconectado");
    }
}
