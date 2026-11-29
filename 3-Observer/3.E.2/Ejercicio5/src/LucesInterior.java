public class LucesInterior implements ObservadorLuz {
    public void cambiarIluminacion(int intensidad) {
        if (intensidad > 70) System.out.println("Luces: atenuación activada.");
        else System.out.println("Luces: intensidad normal.");
    }
}
