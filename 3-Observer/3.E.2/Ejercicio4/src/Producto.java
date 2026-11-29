import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Producto {
    private final String nombre;
    private double precio;
    private final List<ObservadorPrecio> observadores = new CopyOnWriteArrayList<>();
    public Producto(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
    public void suscribir(ObservadorPrecio o) { if (!observadores.contains(o)) observadores.add(o); }
    public void desuscribir(ObservadorPrecio o) { observadores.remove(o); }
    public void actualizarPrecio(double nuevo) {
        if (nuevo < 0) { System.out.println("Precio inválido."); return; }
        double anterior = precio;
        precio = nuevo;
        if (nuevo < anterior) {
            double rebaja = ((anterior - nuevo) / anterior) * 100;
            for (ObservadorPrecio o : observadores) o.precioReducido(nombre, anterior, nuevo, rebaja);
        }
    }
}
