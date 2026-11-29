import java.util.HashMap;
import java.util.Map;

public class RegistroEnemigos {
    private final Map<String, CreadorEnemigo> creadores = new HashMap<>();

    public void registrar(String tipo, CreadorEnemigo creador) {
        if (tipo == null || tipo.isBlank() || creador == null) {
            throw new IllegalArgumentException("Tipo y creador son obligatorios.");
        }
        creadores.put(tipo.toLowerCase(), creador);
    }

    public Enemigo crear(String tipo) {
        CreadorEnemigo creador = creadores.get(tipo == null ? "" : tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de enemigo no registrado: " + tipo);
        }
        return creador.crearEnemigo();
    }
}
