import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MercadoDivisas {
    private final List<ObservadorDivisa> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private double valor;
    public MercadoDivisas(String nombre, double inicial) { this.nombre = nombre; this.valor = inicial; }
    public void suscribir(ObservadorDivisa o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorDivisa o) { observadores.remove(o); }
    public void actualizar(double nuevoValor) {
        double anterior = valor;
        valor = nuevoValor;
        double diferencia = anterior == 0 ? 0 : (nuevoValor - anterior) / anterior * 100;
        CotizacionDivisa datos = new CotizacionDivisa(nombre, valor, diferencia);
        for (ObservadorDivisa o : observadores) o.actualizar(datos);
    }
}
