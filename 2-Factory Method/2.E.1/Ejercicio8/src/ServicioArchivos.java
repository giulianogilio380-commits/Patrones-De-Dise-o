public class ServicioArchivos {
    private final compresorMuestra creador;

    public ServicioArchivos(compresorMuestra creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador no puede ser nulo.");
        }
        this.creador = creador;
    }

    public void guardarComprimido(String nombreArchivo) {
        System.out.println(creador.comprimirArchivo(nombreArchivo));
    }
}
