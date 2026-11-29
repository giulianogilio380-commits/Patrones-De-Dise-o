public class PrevencionLavado implements ObservadorRiesgo {
    public String obtenerNombre() { return "Prevención de lavado"; }
    public void procesar(String cliente, String nivel) {
        System.out.println("Prevención de lavado analizó " + cliente + ": " + nivel);
    }
}
