public class Main {
    public static void main(String[] args) {
        personajeMuestra creador;

        // 1. Crear un Guerrero
        creador = new crearGuerrero();
        creador.mostrarPersonaje();

        // 2. Crear un Mago
        creador = new crearMago();
        creador.mostrarPersonaje();

        // 3. Crear un Arquero
        creador = new crearArquero();
        creador.mostrarPersonaje();
    }
}
