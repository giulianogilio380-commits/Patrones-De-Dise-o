import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Producto {
    private final String nombre;
    private int stock;
    private final int umbral;
    private final List<ObservadorStock> observadores = new CopyOnWriteArrayList<>();
    private boolean alertaEnviada;

    public Producto(String nombre, int stock, int umbral) {
        this.nombre = nombre; this.stock = stock; this.umbral = umbral;
    }
    public void suscribir(ObservadorStock o) { observadores.add(o); }
    public void desuscribir(ObservadorStock o) { observadores.remove(o); }
    public void vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            System.out.println("Cantidad de venta inválida.");
            return;
        }
        stock -= cantidad;
        System.out.println("Venta realizada. Stock: " + stock);
        if (stock < umbral && !alertaEnviada) {
            alertaEnviada = true;
            for (ObservadorStock o : observadores) o.actualizar(nombre, stock, umbral);
        }
        if (stock >= umbral) alertaEnviada = false;
    }
}
