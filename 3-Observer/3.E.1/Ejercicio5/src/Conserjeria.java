public class Conserjeria implements ObservadorEmergencia {
    public void atenderAlerta(String ubicacion, int nivel) {
        System.out.println("Conserjería avisada: revisar " + ubicacion);
    }
}
