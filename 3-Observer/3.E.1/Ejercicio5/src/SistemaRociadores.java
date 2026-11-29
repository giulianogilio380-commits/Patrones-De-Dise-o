public class SistemaRociadores implements ObservadorEmergencia {
    public void atenderAlerta(String ubicacion, int nivel) {
        System.out.println("Rociadores activados en " + ubicacion);
    }
}
