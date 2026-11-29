public class SensorTemperatura extends Sujeto {
    private double temperatura;

    public void cambiarTemperatura(double nuevaTemperatura) {
        temperatura = nuevaTemperatura;
        System.out.println("\nTemperatura actualizada: " + temperatura + " °C");
        notificar(temperatura);
    }
}
