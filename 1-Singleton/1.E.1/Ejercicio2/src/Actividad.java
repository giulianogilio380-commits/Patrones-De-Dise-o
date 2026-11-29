import java.time.LocalDateTime;
public record Actividad(LocalDateTime fecha, String sector, String descripcion) {
    @Override public String toString() {
        return fecha + " | " + sector + " | " + descripcion;
    }
}
