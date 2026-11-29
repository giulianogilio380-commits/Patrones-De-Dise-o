import java.time.LocalDateTime;
public record RegistroAuditoria(String observador, boolean exitoso, String detalle, LocalDateTime fecha) {
}
