import java.time.LocalDateTime;
public record ResultadoAuditoria(String observador, boolean exitoso, String detalle, LocalDateTime fecha) {
}
