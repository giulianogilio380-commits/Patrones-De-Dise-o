import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroInsumos {
    private static final RegistroInsumos INSTANCIA = new RegistroInsumos();
    private final List<Movimiento> movimientos = new ArrayList<>();

    private RegistroInsumos() {
    }

    public static RegistroInsumos getInstancia() {
        return INSTANCIA;
    }

    public synchronized void registrar(String codigo, String tipo, int cantidad, String sector) {
        if (codigo == null || codigo.isBlank() || cantidad <= 0) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        if (!tipo.equals("ENTRADA") && !tipo.equals("SALIDA")) {
            throw new IllegalArgumentException("Tipo inválido");
        }

        int saldoActual = saldo(codigo);
        if (tipo.equals("SALIDA") && cantidad > saldoActual) {
            throw new IllegalStateException("Saldo insuficiente");
        }

        Movimiento movimiento = new Movimiento(
                codigo, tipo, cantidad, sector, LocalDateTime.now());
        movimientos.add(movimiento);
    }

    public synchronized int saldo(String codigo) {
        int total = 0;
        for (Movimiento movimiento : movimientos) {
            if (movimiento.codigo().equals(codigo)) {
                if (movimiento.tipo().equals("ENTRADA")) {
                    total += movimiento.cantidad();
                } else {
                    total -= movimiento.cantidad();
                }
            }
        }
        return total;
    }

    public synchronized List<Movimiento> historial() {
        return new ArrayList<>(movimientos);
    }

    public synchronized List<Movimiento> porInsumo(String codigo) {
        List<Movimiento> resultado = new ArrayList<>();
        for (Movimiento movimiento : movimientos) {
            if (movimiento.codigo().equals(codigo)) {
                resultado.add(movimiento);
            }
        }
        return resultado;
    }

    public synchronized List<Movimiento> porSector(String sector) {
        List<Movimiento> resultado = new ArrayList<>();
        for (Movimiento movimiento : movimientos) {
            if (movimiento.sector().equalsIgnoreCase(sector)) {
                resultado.add(movimiento);
            }
        }
        return resultado;
    }
}
