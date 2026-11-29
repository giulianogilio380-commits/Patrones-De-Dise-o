public class AvisoWeb implements ObservadorPrecio {
    public void precioReducido(String producto, double anterior, double nuevo, double porcentaje) {
        System.out.println("Aviso web: ¡" + producto + " está en oferta!");
    }
}
