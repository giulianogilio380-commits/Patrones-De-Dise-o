public class PantallaPersonal {
    public void agregar(Libro libro) {
        Catalogo.getInstancia().agregar(libro);
    }

    public void actualizarEjemplares(String codigo, int cantidad) {
        Catalogo.getInstancia().actualizarEjemplares(codigo, cantidad);
    }
}
