import java.util.List;

public class PantallaConsulta {
    public void mostrar() {
        List<Libro> libros = Catalogo.getInstancia().todos();
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }
}
