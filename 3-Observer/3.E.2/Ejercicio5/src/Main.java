public class Main {
    public static void main(String[] args) {
        SensorLuz sensor = new SensorLuz();
        sensor.suscribir(new Persianas());
        sensor.suscribir(new LucesInterior());
        sensor.medir(90);
        sensor.medir(35);
    }
}
