public class DepartamentoMarketing implements ObservadorStock {
    public void actualizar(String producto, int cantidad, int umbral) {
        System.out.println("Marketing: evaluar promoción para " + producto);
    }
}
