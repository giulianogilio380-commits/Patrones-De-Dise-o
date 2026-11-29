public class Main {
    public static void main(String[] args) {
        interfazMuestra creador;

        // 1. Interfaz oscura de escritorio
        creador = new crearOscura();
        creador.mostrarInterfaz();

        System.out.println();

        // 2. Interfaz minimalista movil
        creador = new crearMinimalista();
        creador.mostrarInterfaz();
    }
}
