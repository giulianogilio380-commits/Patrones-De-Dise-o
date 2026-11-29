public class CentralAlarmas implements ObservadorEmergencia {
    public void atenderAlerta(String ubicacion, int nivel) {
        System.out.println("ALARMA ACTIVADA en " + ubicacion + ". Nivel: " + nivel);
    }
}
