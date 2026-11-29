public class Libro {
    private final String codigo, titulo, autor;
    private int ejemplares;
    public Libro(String codigo, String titulo, String autor, int ejemplares) {
        if (codigo == null || codigo.isBlank() || titulo == null || titulo.isBlank() || ejemplares<0) throw new IllegalArgumentException("Datos inválidos");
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
    public void setEjemplares(int n) {
        if (n<0) throw new IllegalArgumentException("Cantidad negativa");
        ejemplares = n;
    }
    public String toString() {
        return codigo + " - " + titulo + " / " + autor + " (" + ejemplares + ")";
    }
}
