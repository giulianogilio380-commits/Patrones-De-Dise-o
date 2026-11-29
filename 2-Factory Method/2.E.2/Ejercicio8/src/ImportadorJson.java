import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Este ejemplo acepta un arreglo JSON simple de textos: ["Ana", "Luis"].
public class ImportadorJson implements Importador {
    private static final Pattern TEXTO = Pattern.compile("\\\"((?:\\\\.|[^\\\"\\\\])*)\\\"");

    @Override
    public List<String> importar(String contenido) {
        if (contenido == null || !contenido.trim().startsWith("[")
                || !contenido.trim().endsWith("]")) {
            throw new IllegalArgumentException("El JSON debe ser un arreglo de textos.");
        }

        String interior = contenido.trim().substring(1, contenido.trim().length() - 1);
        List<String> registros = new ArrayList<>();
        Matcher matcher = TEXTO.matcher(interior);
        while (matcher.find()) {
            registros.add(matcher.group(1).replace("\\\"", "\"").replace("\\\\", "\\"));
        }
        if (registros.isEmpty() && !interior.isBlank()) {
            throw new IllegalArgumentException("No se encontraron textos validos en el JSON.");
        }
        return registros;
    }
}
