import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Mercado {
    private final List<ObservadorCotizacion> observadores = new CopyOnWriteArrayList<>();
    private String activo;
    private double precio;
    public Mercado(String activo, double precioInicial) {
        this.activo = activo; this.precio = precioInicial;
    }
    public void suscribir(ObservadorCotizacion o) { observadores.add(o); }
    public void desuscribir(ObservadorCotizacion o) { observadores.remove(o); }
    public void actualizarPrecio(double nuevoPrecio) {
        double anterior = precio;
        precio = nuevoPrecio;
        double variacion = anterior == 0 ? 0 : ((nuevoPrecio - anterior) / anterior) * 100;
        Cotizacion datos = new Cotizacion(activo, precio, variacion);
        for (ObservadorCotizacion o : observadores) o.actualizar(datos);
    }
}
