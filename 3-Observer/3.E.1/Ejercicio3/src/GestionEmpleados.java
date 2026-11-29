import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestionEmpleados {
    private final List<ObservadorAuditoria> observadores = new CopyOnWriteArrayList<>();
    public void suscribir(ObservadorAuditoria o) { observadores.add(o); }
    public void desuscribir(ObservadorAuditoria o) { observadores.remove(o); }
    public void modificarEmpleado(int id, String nombre) {
        String evento = "Empleado " + id + " modificado. Nuevo nombre: " + nombre;
        System.out.println("Operación realizada.");
        for (ObservadorAuditoria o : observadores) o.registrar(evento);
    }
}
