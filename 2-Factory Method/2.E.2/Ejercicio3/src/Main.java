public class Main {
    public static void main(String[] args) {
        MonitorServidor consola = new MonitorServidor(new CreadorConsola());
        consola.generarAlerta("El servidor esta funcionando correctamente.");

        MonitorServidor archivo = new MonitorServidor(new CreadorArchivo("alertas.txt"));
        archivo.generarAlerta("Se detecto un uso elevado de memoria.");
    }
}
