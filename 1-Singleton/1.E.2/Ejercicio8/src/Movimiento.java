import java.time.LocalDateTime;
public record Movimiento(String codigo, String tipo, int cantidad, String sector, LocalDateTime fecha) {
}
