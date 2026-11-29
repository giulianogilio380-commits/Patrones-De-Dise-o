public class ModuloRobot {
    public void mover(String comando) {
        ControladorHardware controlador = ControladorHardware.getInstancia();
        if (controlador.estaDisponible()) {
            controlador.enviarComando(comando);
        } else {
            System.out.println("Controlador no disponible");
        }
    }
}
