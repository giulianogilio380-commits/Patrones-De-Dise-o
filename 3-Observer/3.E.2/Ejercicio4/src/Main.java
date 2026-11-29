public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Auriculares", 50000);
        producto.suscribir(new CorreoSimulado());
        producto.suscribir(new AvisoWeb());
        producto.actualizarPrecio(42000);
        producto.actualizarPrecio(45000);
    }
}
