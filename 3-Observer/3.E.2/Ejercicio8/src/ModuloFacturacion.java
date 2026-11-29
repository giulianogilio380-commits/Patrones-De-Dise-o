public class ModuloFacturacion implements ObservadorInventario {
    public void cambioStock(String producto, int stock) {
        System.out.println("Facturación recibió cambio de " + producto + ". Stock: " + stock);
    }
}
