public class Persianas implements ObservadorLuz {
    public void cambiarIluminacion(int intensidad) {
        if (intensidad > 70) System.out.println("Persianas: cierre automático.");
        else System.out.println("Persianas: abiertas.");
    }
}
