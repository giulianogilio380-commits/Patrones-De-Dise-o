public class ResultadoEnvio {
    private final double costo;
    private final String tiempoEstimado;

    public ResultadoEnvio(double costo, String tiempoEstimado) {
        this.costo = costo;
        this.tiempoEstimado = tiempoEstimado;
    }

    public void mostrar() {
        System.out.printf(java.util.Locale.US, "Costo de envio: $%.2f%n", costo);
        System.out.println("Tiempo estimado: " + tiempoEstimado);
    }
}
