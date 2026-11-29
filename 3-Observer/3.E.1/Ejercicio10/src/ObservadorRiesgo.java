public interface ObservadorRiesgo {
    String obtenerNombre();
    void procesar(String cliente, String nivel);
}
