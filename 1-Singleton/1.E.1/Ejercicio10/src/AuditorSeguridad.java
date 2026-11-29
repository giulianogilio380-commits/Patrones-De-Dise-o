import java.time.Instant; import java.util.*;
public enum AuditorSeguridad {
    INSTANCIA;
    private final List<EventoAuditoria> eventos=new ArrayList<>();
    private long secuencia=0;
    private Instant ultimaMarca=Instant.MIN;
    public static AuditorSeguridad getInstancia(){return INSTANCIA;}
    public synchronized void registrar(String sesion,String descripcion){
        if(sesion==null||sesion.isBlank()||descripcion==null||descripcion.isBlank())throw new IllegalArgumentException("Datos inválidos");
        Instant ahora=Instant.now();
        if(!ahora.isAfter(ultimaMarca)) ahora=ultimaMarca.plusNanos(1);
        ultimaMarca=ahora;
        eventos.add(new EventoAuditoria(++secuencia,ahora,sesion,descripcion));
    }
    public synchronized int cantidad(){return eventos.size();}
    public synchronized List<EventoAuditoria> trazaCompleta(){return new ArrayList<>(eventos);}
}
