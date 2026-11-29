public interface ObservadorRegulatorio {
    String nombre();
    void procesar(String cuenta, String nivel);
}
