import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Catalogo {
    private static final Catalogo INSTANCIA = new Catalogo();
    private final Map<String, Libro> libros = new LinkedHashMap<>();

    private Catalogo() {
    }

    public static Catalogo getInstancia() {
        return INSTANCIA;
    }

    public synchronized void agregar(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser null.");
        }
        if (libros.containsKey(libro.getCodigo())) {
            throw new IllegalArgumentException("El código ya existe.");
        }
        libros.put(libro.getCodigo(), libro);
    }

    public synchronized List<Libro> buscar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar un título o autor para buscar.");
        }

        List<Libro> encontrados = new ArrayList<>();
        String busqueda = texto.toLowerCase();

        for (Libro libro : libros.values()) {
            if (libro.getTitulo().toLowerCase().contains(busqueda)
                    || libro.getAutor().toLowerCase().contains(busqueda)) {
                encontrados.add(libro);
            }
        }
        return new ArrayList<>(encontrados);
    }

    public synchronized void actualizarEjemplares(String codigo, int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        Libro libro = libros.get(codigo);
        if (libro == null) {
            throw new IllegalArgumentException("Libro inexistente.");
        }

        // Se reemplaza el objeto por uno nuevo. Libro no permite cambios externos.
        Libro actualizado = new Libro(
                libro.getCodigo(), libro.getTitulo(), libro.getAutor(), cantidad);
        libros.put(codigo, actualizado);
    }

    public synchronized List<Libro> todos() {
        return new ArrayList<>(libros.values());
    }
}
