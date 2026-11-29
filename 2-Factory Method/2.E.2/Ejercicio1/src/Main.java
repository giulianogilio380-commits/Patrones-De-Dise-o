public class Main {
    public static void main(String[] args) {
        CreadorPerfil creador;

        creador = new CreadorEstudiante();
        creador.mostrarPerfil();

        creador = new CreadorDocente();
        creador.mostrarPerfil();
    }
}
