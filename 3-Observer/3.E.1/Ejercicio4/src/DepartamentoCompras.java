public class DepartamentoCompras implements ObservadorStock {
    public void actualizar(String producto, int cantidad, int umbral) {
        System.out.println("Compras: reponer " + producto + ". Stock " + cantidad + ", mínimo " + umbral);
    }
}
