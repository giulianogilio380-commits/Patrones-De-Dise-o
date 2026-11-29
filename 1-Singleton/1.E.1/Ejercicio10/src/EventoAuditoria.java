import java.time.Instant;
public record EventoAuditoria(long numero, Instant fecha, String sesion, String descripcion) {
}
