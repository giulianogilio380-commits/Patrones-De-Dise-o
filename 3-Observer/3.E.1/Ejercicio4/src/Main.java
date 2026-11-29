public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Teclado", 12, 5);
        producto.suscribir(new DepartamentoCompras());
        producto.suscribir(new DepartamentoMarketing());
        producto.vender(4);
        producto.vender(4);
    }
}
