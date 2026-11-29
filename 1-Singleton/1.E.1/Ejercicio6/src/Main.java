public class Main {
    public static void main(String[] args) {
        Vista inicio = new Vista("Inicio");
        Vista perfil = new Vista("Perfil");

        inicio.mostrar();
        GestorTemas.getInstancia().cambiarTema(GestorTemas.Tema.OSCURO);
        perfil.mostrar();
        inicio.mostrar();
    }
}
