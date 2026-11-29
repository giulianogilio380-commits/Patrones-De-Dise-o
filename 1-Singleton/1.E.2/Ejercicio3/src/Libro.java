public class Libro {
    private final String codigo;
    private final String titulo;
    private final String autor;
    private final int ejemplares;

    public Libro(String codigo, String titulo, String autor, int ejemplares) {
        if (codigo == null || codigo.isBlank()
                || titulo == null || titulo.isBlank()
                || autor == null || autor.isBlank()
                || ejemplares < 0) {
            throw new IllegalArgumentException("Datos del libro inválidos.");
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getEjemplares() {
        return ejemplares;
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " / " + autor + " (" + ejemplares + ")";
    }
}
