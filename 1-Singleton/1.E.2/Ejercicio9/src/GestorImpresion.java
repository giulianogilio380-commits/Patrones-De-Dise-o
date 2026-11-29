import java.util.*;
import java.util.concurrent.*;
public class GestorImpresion {
    private static final GestorImpresion INSTANCIA = new GestorImpresion();
    private final BlockingQueue<Documento> cola = new LinkedBlockingQueue<>();
    private final Set<String> ids = new HashSet<>();
    private final List<Documento> procesados = Collections.synchronizedList(new ArrayList<>());
    private GestorImpresion() {
    }
    public static GestorImpresion getInstancia() {
        return INSTANCIA;
    }
    public synchronized void encolar(Documento d) {
        if (d.paginas() <= 0 || !ids.add(d.id())) throw new IllegalArgumentException("Documento inválido o ID repetido");
        cola.add(d);
    }
    public Documento procesarUno() throws InterruptedException {
        Documento d = cola.poll();
        if (d != null) {
            System.out.println("Imprimiendo " + d.nombre() + " de " + d.sector());
            procesados.add(d);
        }
        return d;
    }
    public int pendientes() {
        return cola.size();
    }
    public List<Documento> informe() {
        synchronized (procesados) {
            return new ArrayList<>(procesados);
        }
    }
}
