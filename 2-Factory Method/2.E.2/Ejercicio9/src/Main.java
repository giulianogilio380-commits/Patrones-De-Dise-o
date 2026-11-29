public class Main {
    public static void main(String[] args) {
        RegistroSensores registro = new RegistroSensores();
        registro.registrar("MODBUS", new CreadorModBus());
        registro.registrar("I2C", new CreadorI2C());
        registro.registrar("SPI", new CreadorSPI());

        Sensor sensor = registro.crear("MODBUS", new ConfiguracionSensor("COM3", 10, 100));
        System.out.println("Estado inicial: " + sensor.getEstado());
        System.out.println(sensor.leer());
        sensor.cerrar();
        System.out.println("Estado final: " + sensor.getEstado());
    }
}
