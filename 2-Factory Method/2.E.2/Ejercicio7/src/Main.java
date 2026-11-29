public class Main {
    public static void main(String[] args) {
        CreadorInterfaz creador = new CreadorEscritorio();
        System.out.println("INTERFAZ DE ESCRITORIO");
        creador.mostrarInterfaz();

        System.out.println();

        creador = new CreadorMovil();
        System.out.println("INTERFAZ MOVIL");
        creador.mostrarInterfaz();
    }
}
