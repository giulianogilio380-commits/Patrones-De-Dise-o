import java.util.List;
public class ReporteFinanciero {
    private final String titulo;
    private final List<String> encabezados;
    private final List<List<String>> filas;

    public ReporteFinanciero(String titulo, List<String> encabezados, List<List<String>> filas) {
        this.titulo = titulo;
        this.encabezados = encabezados;
        this.filas = filas;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<String> getEncabezados() {
        return encabezados;
    }

    public List<List<String>> getFilas() {
        return filas;
    }
}

