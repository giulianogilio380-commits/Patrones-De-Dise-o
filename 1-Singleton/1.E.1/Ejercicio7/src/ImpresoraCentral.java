import java.util.*;
public class ImpresoraCentral {
    private static final ImpresoraCentral INSTANCIA = new ImpresoraCentral();
    private final Queue<Documento> cola = new ArrayDeque<>();
    private ImpresoraCentral() {
    }
    public static ImpresoraCentral getInstancia() {
        return INSTANCIA;
    }
    public synchronized void encolar(Documento d) {
        cola.add(d);
        System.out.println("Encolado: " + d.nombre() + " de " + d.autor());
    }
    public synchronized void procesar() {
        while (!cola.isEmpty()) {
            Documento d = cola.remove();
            System.out.println("Imprimiendo: " + d.nombre() + " | Autor: " + d.autor());
        }
    }
    public synchronized int pendientes() {
        return cola.size();
    }
}
