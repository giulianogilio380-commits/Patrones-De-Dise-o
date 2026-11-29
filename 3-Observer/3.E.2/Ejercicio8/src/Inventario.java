import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Inventario {
    private final String producto;
    private int stock;
    private final List<ObservadorInventario> observadores = new CopyOnWriteArrayList<>();
    public Inventario(String producto, int stock) { this.producto = producto; this.stock = stock; }
    public void suscribir(ObservadorInventario o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorInventario o) { observadores.remove(o); }
    public void modificarStock(int cambio) {
        if (stock + cambio < 0) { System.out.println("No hay stock suficiente."); return; }
        stock += cambio;
        for (ObservadorInventario o : observadores) o.cambioStock(producto, stock);
    }
}
