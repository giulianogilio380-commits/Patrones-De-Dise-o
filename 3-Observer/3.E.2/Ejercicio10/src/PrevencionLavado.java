public class PrevencionLavado implements ObservadorRegulatorio {
    public String nombre() { return "Prevención de lavado"; }
    public void procesar(String cuenta, String nivel) {
        System.out.println("Prevención de lavado revisó " + cuenta + " (" + nivel + ")");
    }
}
