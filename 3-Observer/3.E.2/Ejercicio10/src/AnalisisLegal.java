public class AnalisisLegal implements ObservadorRegulatorio {
    public String nombre() { return "Análisis legal"; }
    public void procesar(String cuenta, String nivel) {
        System.out.println("Análisis legal revisó " + cuenta + " (" + nivel + ")");
    }
}
