public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario("Mouse", 20);
        inventario.suscribir(new ModuloFacturacion());
        inventario.suscribir(new ModuloEstadisticas());
        inventario.modificarStock(-3);
        inventario.modificarStock(10);
    }
}
