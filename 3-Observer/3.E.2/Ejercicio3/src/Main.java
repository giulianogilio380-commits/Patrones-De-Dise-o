public class Main {
    public static void main(String[] args) {
        Marcador marcador = new Marcador();
        marcador.suscribir(new PantallaJuego());
        RegistroRecord record = new RegistroRecord();
        marcador.suscribir(record);
        marcador.sumarPuntos(100);
        marcador.sumarPuntos(50);
        marcador.desuscribir(record);
        marcador.sumarPuntos(25);
    }
}
