public class OrganismoRegulador implements ObservadorRegulatorio {
    public String nombre() { return "Organismo regulador"; }
    public void procesar(String cuenta, String nivel) {
        System.out.println("Organismo regulador recibió el cambio de " + cuenta);
    }
}
