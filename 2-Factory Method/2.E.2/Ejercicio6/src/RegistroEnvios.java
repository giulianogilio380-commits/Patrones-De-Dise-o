import java.util.EnumMap;
import java.util.Map;

public class RegistroEnvios {
    private final Map<TipoEnvio, CreadorEnvio> creadores = new EnumMap<>(TipoEnvio.class);

    public void registrar(TipoEnvio tipo, CreadorEnvio creador) {
        if (tipo == null || creador == null) {
            throw new IllegalArgumentException("Tipo y creador son obligatorios.");
        }
        creadores.put(tipo, creador);
    }

    public ResultadoEnvio calcular(PedidoEnvio pedido) {
        if (pedido == null || pedido.getTipoEnvio() == null) {
            throw new IllegalArgumentException("El pedido debe indicar el tipo de envio.");
        }
        CreadorEnvio creador = creadores.get(pedido.getTipoEnvio());
        if (creador == null) {
            throw new IllegalArgumentException("No hay un servicio registrado para ese envio.");
        }
        return creador.procesar(pedido);
    }
}
