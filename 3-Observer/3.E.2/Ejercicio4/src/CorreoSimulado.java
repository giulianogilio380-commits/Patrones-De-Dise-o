public class CorreoSimulado implements ObservadorPrecio {
    public void precioReducido(String producto, double anterior, double nuevo, double porcentaje) {
        System.out.printf("Correo: %s bajó de $%.2f a $%.2f (%.1f%% menos).%n", producto, anterior, nuevo, porcentaje);
    }
}
