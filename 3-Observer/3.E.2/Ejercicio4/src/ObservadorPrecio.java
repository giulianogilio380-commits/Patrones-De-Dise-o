public interface ObservadorPrecio {
    void precioReducido(String producto, double anterior, double nuevo, double porcentaje);
}
