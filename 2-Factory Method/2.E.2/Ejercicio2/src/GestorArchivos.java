import java.io.IOException;

public class GestorArchivos {
    private final Almacenamiento almacenamiento;

    public GestorArchivos(CreadorAlmacenamiento creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador es obligatorio.");
        }
        this.almacenamiento = creador.crearAlmacenamiento();
    }

    public void guardarArchivo(String nombre, String contenido) throws IOException {
        almacenamiento.guardar(nombre, contenido);
    }

    public void mostrarArchivo(String nombre) throws IOException {
        System.out.println("Contenido recuperado: " + almacenamiento.recuperar(nombre));
    }
}
