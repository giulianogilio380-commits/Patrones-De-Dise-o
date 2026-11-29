import java.util.List;

public class ServicioImportacion {
    private final Importador importador;

    public ServicioImportacion(CreadorImportador creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador es obligatorio.");
        }
        importador = creador.crearImportador();
    }

    public void procesar(String contenido) {
        List<String> registros = importador.importar(contenido);
        for (String registro : registros) {
            System.out.println("Registro importado: " + registro);
        }
    }
}
