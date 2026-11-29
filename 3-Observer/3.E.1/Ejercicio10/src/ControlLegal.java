public class ControlLegal implements ObservadorRiesgo {
    public String obtenerNombre() { return "Cumplimiento legal"; }
    public void procesar(String cliente, String nivel) {
        System.out.println("Control legal revisó " + cliente + ": " + nivel);
    }
}
