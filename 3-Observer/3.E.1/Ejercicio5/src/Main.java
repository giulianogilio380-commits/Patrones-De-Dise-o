public class Main {
    public static void main(String[] args) {
        SensorHumo plantaBaja = new SensorHumo("Planta baja, oficina 3");
        plantaBaja.suscribir(new CentralAlarmas());
        plantaBaja.suscribir(new SistemaRociadores());
        plantaBaja.suscribir(new Conserjeria());
        plantaBaja.detectarHumo(7);
    }
}
