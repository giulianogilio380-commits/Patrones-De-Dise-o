public class ModuloEstadisticas implements ObservadorInventario {
    public void cambioStock(String producto, int stock) {
        System.out.println("Estadísticas actualizaron " + producto + ": " + stock);
    }
}
