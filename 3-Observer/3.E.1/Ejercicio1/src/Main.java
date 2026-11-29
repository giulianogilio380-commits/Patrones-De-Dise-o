public class Main {
    public static void main(String[] args) {
        SensorTemperatura sensor = new SensorTemperatura();
        Pantalla pantalla1 = new Pantalla("Pantalla del hall");
        Pantalla pantalla2 = new Pantalla("Pantalla del comedor");
        sensor.suscribir(pantalla1);
        sensor.suscribir(pantalla2);
        sensor.cambiarTemperatura(22.5);
        sensor.desuscribir(pantalla2);
        sensor.cambiarTemperatura(25.0);
    }
}
