public class Main {
    public static void main(String[] args) {
        ControladorHardware controlador = ControladorHardware.getInstancia();
        ModuloRobot modulo = new ModuloRobot();

        System.out.println("Disponible: " + controlador.estaDisponible());
        modulo.mover("MOVER BRAZO 45");
        System.out.println("Estado: " + controlador.leerEstado());
        System.out.println("Misma referencia: "
                + (controlador == ControladorHardware.getInstancia()));
    }
}
