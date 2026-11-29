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
        if (libros.containsKey(libro.getCodigo())) {
            throw new IllegalArgumentException("Código duplicado");
        }
        libros.put(libro.getCodigo(), libro);
    }

    public synchronized List<Libro> buscar(String texto) {
        List<Libro> encontrados = new ArrayList<>();
        String busqueda = texto.toLowerCase();

        for (Libro libro : libros.values()) {
            boolean coincideTitulo = libro.getTitulo().toLowerCase().contains(busqueda);
            boolean coincideAutor = libro.getAutor().toLowerCase().contains(busqueda);

            if (coincideTitulo || coincideAutor) {
                encontrados.add(libro);
            }
        }
        return encontrados;
    }

    public synchronized void actualizarEjemplares(String codigo, int cantidad) {
        Libro libro = libros.get(codigo);
        if (libro == null) {
            throw new IllegalArgumentException("Libro inexistente");
        }
        libro.setEjemplares(cantidad);
    }

    public synchronized List<Libro> todos() {
        return new ArrayList<>(libros.values());
    }
}
