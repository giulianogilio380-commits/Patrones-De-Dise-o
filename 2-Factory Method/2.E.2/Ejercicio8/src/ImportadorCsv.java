import java.util.ArrayList;
import java.util.List;

public class ImportadorCsv implements Importador {
    @Override
    public List<String> importar(String contenido) {
        validarContenido(contenido);
        List<String> registros = new ArrayList<>();
        for (String linea : contenido.split("\\R")) {
            if (!linea.isBlank()) {
                registros.add(linea.trim());
            }
        }
        return registros;
    }

    private void validarContenido(String contenido) {
        if (contenido == null || contenido.isBlank()) {
            throw new IllegalArgumentException("El CSV esta vacio.");
        }
    }
}
