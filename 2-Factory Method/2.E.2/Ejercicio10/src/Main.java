public class Main {
    public static void main(String[] args) {
        CreadorTitulo creador = new CreadorTituloArgentina();
        SolicitudTitulo solicitud = new SolicitudTitulo(
                "Argentina", "40123456", "Maria Perez",
                "San Martin, Mendoza", "MZA-12345");

        Titulo titulo = creador.emitir(solicitud);
        titulo.mostrar();
    }
}
